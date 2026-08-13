let images = [
    "images/slider/banner1.png",
    "images/slider/banner2.png",
    "images/slider/banner3.png"
];

let index = 0;

setInterval(() => {
    index = (index + 1) % images.length;
    document.getElementById("sliderImage").src = images[index];
}, 3000);