let points = 100;

const items = [
  { name: "기본티", part: "top", img: "URL1", price: 0 },
  { name: "수트", part: "top", img: "URL2", price: 50 },
  { name: "GUUCCI패딩", part: "top", img: "URL3", price: 300 },

  { name: "청바지", part: "bottom", img: "URL4", price: 0 },
  { name: "공주드레스", part: "bottom", img: "URL5", price: 150 }
];

const shop = document.getElementById("shop");
const pointDisplay = document.getElementById("point");

function renderShop() {
  shop.innerHTML = "";

  items.forEach(item => {
    const div = document.createElement("div");
    div.className = "item";

    const img = document.createElement("img");
    img.src = item.img;
    div.appendChild(img);

    if (item.price > 0) {
      div.classList.add("locked");

      const overlay = document.createElement("div");
      overlay.className = "overlay";
      overlay.innerText = item.name;
      div.appendChild(overlay);
    }

    div.onclick = () => selectItem(item);

    shop.appendChild(div);
  });
}

function selectItem(item) {
  if (item.price > 0) {
    if (points >= item.price) {
      points -= item.price;
      pointDisplay.innerText = points;
      equip(item);
    } else {
      alert("포인트가 부족합니다.");
      return;
    }
  } else {
    equip(item);
  }
}

function equip(item) {
  document.getElementById(item.part).src = item.img;
}

renderShop();
