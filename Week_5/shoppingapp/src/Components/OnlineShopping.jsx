import React, { Component } from "react";
import Cart from "./Cart";

class OnlineShopping extends Component {
  render() {
    const items = [
      { itemName: "Laptop", price: 65000 },
      { itemName: "Mobile", price: 25000 },
      { itemName: "Headphones", price: 3000 },
      { itemName: "Keyboard", price: 1500 },
      { itemName: "Mouse", price: 800 }
    ];

    return (
      <div>
        <h1>Online Shopping</h1>

        <table border="1" cellPadding="10">
          <thead>
            <tr>
              <th>Item Name</th>
              <th>Price</th>
            </tr>
          </thead>

          <tbody>
            {items.map((item, index) => (
              <Cart
                key={index}
                itemName={item.itemName}
                price={item.price}
              />
            ))}
          </tbody>
        </table>
      </div>
    );
  }
}

export default OnlineShopping;