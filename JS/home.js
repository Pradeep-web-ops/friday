let loggedIn=localStorage.getItem('loggedIn')

if(loggedIn!=='true')
{
    alert('Please login');
    window.location.href="../HTML/login.html"
}


let logOut=document.getElementById('loggedOut');
logOut.addEventListener('click',()=>{
    localStorage.removeItem('loggedIn');
    window.location.href="../HTML/login.html"
})


let cart=[];
let products=[
    {
        id:1,
        name:"pizza onion",
        price:"199rs",
        category:"pizza",
        image:""
    },
    {
        id:2,
        name:"pizza pepper",
        price:"299rs",
        category:"pizza",
        image:""
    },
    {
        id:3,
        name:"cheese burger",
        price:"199rs",
        category:"burger",
        image:""
    },
    {
        id:4,
        name:"chicken pepper",
        price:"299rs",
        category:"burger",
        image:""
    },
]

function displayProducts(data)
{
    let productContainer=document.getElementById('products');
    productContainer.innerHTML="";
    data.forEach(item =>{
        productContainer.innerHTML+=`
        <div id="card">
            <img ${item.image} />  
            <div id="content">
                <h3>${item.name}</h3>
                <p>${item.category}</p>
                <h5>${item.price}</h5>
                <button onclick='addToCart${item.id}'>Add to cart</button>
            </div>
        </div>
        `;
    });
}
displayProducts();

function addToCart()
{
    let product=products.find((item)=>{
        item.id===id;
    })

    let existing=cart.find((item)=>{item.id==id})
    if(existing)
    {
        existing.qty++;
    }
    else{
        cart.push()
    }
    updateCart()
}

function updateCart()
{
    let cartItems=document.getElementById('card-items');
    let total=document.getElementById('total');
    cartItems.forEach((item)=>{
        totalPrice=item.price*item.qty;
        totalPrice.innerHTML=+`
        <div id="card">
        <h3>${item.name}</h3>
        <p>${item.category}</p>
        <h6>${item.price}</h6>
        <button onclick='add(${item.id})'>+</button><button onclick='sub(${item.id})'>-</button>
        <button onclick='remove(${item.id})'>remove</button>
        </div>
    `})
}

function changeQty(id,value)
{
    let change = cart.find((item)=>item.id===id);
    if(item.qty<=0)
    {
        cart=cart.filter((item)=>{
            item.qty!==item;
        })
    }
    updateCart()
}

// function changeQty(id, value) {
//     let item = cart.find(item => item.id === id);

//     if (item) {
//         item.qty += value;

//         if (item.qty <= 0) {
//             cart = cart.filter(item => item.id !== id);
//         }
//     }

//     updateCart();
// }

let searchItem=document.getElementById('search');
searchItem.addEventListener('input',(item)=>{
    const filter=item.target.value;
    if(filter==="All")
    {
        displayProducts(item);
    }
    else{
        return item.category==category;
    }
    displayProducts(filter);
})

let input=document.getElementById('click',(item)=>{
    const filtered=item.item.target.value;
    if(!filtered)
    {
        alert("Items not found");
    }else{
        return item.lowerCase().includes(value);
    }
})


