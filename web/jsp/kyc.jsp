<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<title>KYC</title>
<link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="header">KYC Verification</div>

<div class="container">

<h2>Complete Your KYC</h2>

<s:actionerror/>

<s:form action="submitKyc" enctype="multipart/form-data">

<label>Aadhaar</label>
<input type="text" name="aadhaar" required/>

<label>PAN</label>
<input type="text" name="pan" required/>

<label>ID Card</label>
<input type="file" id="idCard" name="idCard" accept="image/*" required onchange="validateIdImage()"/>

<br><br>

<img id="idPreview" width="250" style="display:none; border-radius:10px;"/>

<br><br>

<h3 style="margin-top:30px;">Live Face Verification</h3>
<p style="color:gray;">Ensure proper lighting and clear face</p>

<video id="video" width="300" height="200" autoplay muted playsinline></video>

<br><br>

<div style="display:flex; gap:10px; justify-content:center;">
    <button type="button" class="btn" onclick="startCamera()">Start Camera</button>
    <button type="button" class="btn" onclick="detectFace()">Capture Face</button>
</div>

<p id="status" style="color:blue; text-align:left;"></p>

<input type="hidden" name="faceData" id="faceData"/>

<br><br>

<input type="button" value="Submit KYC" class="btn"
onclick="handleSubmit(this)" />

</s:form>

</div>

<script src="${pageContext.request.contextPath}/js/face-api.min.js"></script>

<script>
//================= GLOBAL =================
let idDescriptor = null;
let liveDescriptor = null;

const video = document.getElementById("video");
const status = document.getElementById("status");

// LOG
function log(msg) {
    console.log(msg);
    status.innerText += msg + "\n";
}

// ================= CAMERA =================
async function startCamera() {
    try {
        const stream = await navigator.mediaDevices.getUserMedia({ video: true });
        video.srcObject = stream;

        video.onloadedmetadata = () => video.play();

        log("Camera started");
    } catch (err) {
        alert("Camera error: " + err.message);
    }
}

// ================= LOAD MODELS =================
async function loadModels() {

    const MODEL_URL = '${pageContext.request.contextPath}/models';

    log("Loading models...");

    try {

        await faceapi.nets.tinyFaceDetector.loadFromUri(MODEL_URL);
        log("TinyFaceDetector loaded");

        await faceapi.nets.faceLandmark68Net.loadFromUri(MODEL_URL);
        log("Landmarks loaded");

        await faceapi.nets.faceRecognitionNet.loadFromUri(MODEL_URL);
        log("Recognition loaded");

        log("ALL MODELS LOADED SUCCESSFULLY");

    } catch (error) {
        console.error(error);
        log("MODEL LOAD ERROR");
        alert("Model loading failed. Check console.");
    }
}

// ================= PROCESS ID IMAGE =================
async function processIdImage(file) {

    const reader = new FileReader();

    reader.onload = async function () {

        const img = new Image();
        img.src = reader.result;

        document.getElementById("idPreview").src = reader.result;
        document.getElementById("idPreview").style.display = "block";

        img.onload = async () => {

            log("Detecting face in ID...");

            const detection = await faceapi
                .detectSingleFace(
                    img,
                    new faceapi.TinyFaceDetectorOptions({
                        inputSize: 512,
                        scoreThreshold: 0.3
                    })
                )
                .withFaceLandmarks()
                .withFaceDescriptor();

            if (!detection) {
                alert("No face found in ID!");
                idDescriptor = null;
                return;
            }

            idDescriptor = detection.descriptor;

            log("ID face captured");
        };
    };

    reader.readAsDataURL(file);
}

// ================= HANDLE FILE INPUT =================
function validateIdImage() {
    const file = document.getElementById("idCard").files[0];

    if (!file) return;

    processIdImage(file);
}

// ================= LIVE FACE =================
async function detectFace() {

    if (!video.srcObject) {
        alert("Start camera first!");
        return;
    }

    log("Detecting live face...");

    const detection = await faceapi
        .detectSingleFace(
            video,
            new faceapi.TinyFaceDetectorOptions({
                inputSize: 512,
                scoreThreshold: 0.3
            })
        )
        .withFaceLandmarks()
        .withFaceDescriptor();

    if (!detection) {
        alert("Live face not detected!");
        return;
    }

    liveDescriptor = detection.descriptor;

    log("Live face captured");
}

// ================= MATCHING =================
function compareFaces() {

    if (!idDescriptor || !liveDescriptor) {
        alert("Capture both ID and live face!");
        return false;
    }

    const distance = faceapi.euclideanDistance(idDescriptor, liveDescriptor);

    log("Distance: " + distance);

    if (distance < 0.5) {
        log("MATCH SUCCESS");
        return true;
    } else {
        log("MATCH FAILED");
        alert("Face mismatch!");
        return false;
    }
}

// ================= FINAL SUBMIT =================
function validateBeforeSubmit() {

    if (!compareFaces()) {
        return false;
    }

    // OPTIONAL: send descriptor to backend
    document.getElementById("faceData").value =
        JSON.stringify(liveDescriptor);

    return true;
}

function handleSubmit(btn) {

    if (!validateBeforeSubmit()) {
        return;
    }

    // Disable button + UI feedback
    btn.disabled = true;
    btn.value = "Processing...";

    console.log("Submitting form...");

    // Submit form manually
    btn.form.submit();
}
// ================= INIT =================
window.onload = async function () {
    await loadModels();
};
</script>

</body>
</html>