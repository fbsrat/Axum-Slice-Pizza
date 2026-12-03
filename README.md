
🍕 Axum-Slice Pizza

Fresh Taste. 

📖 About My Project

Axum-Slice Pizza is a Java-based Point of Sale (POS) application that I developed as part of my Application Development capstone project.

I wanted to create more than just a basic ordering system. My goal was to combine my technical knowledge with creativity and build an application that provides a realistic, enjoyable customer experience. I gave the application a Habesha-inspired identity to add a personal touch to my project.

✨ Main Features

Customize pizzas with different sizes, crusts, toppings, sauces, and sides.

Choose between regular and extra premium toppings.

Order signature Margherita and Veggie pizzas.

Customize signature pizzas by adding or removing toppings.

Select different drink flavors, sizes, and ice preferences.

Add garlic knots to the shopping cart.

Automatically calculate subtotal, 10% tax, and final total.

Select dine-in or takeout during checkout.

Choose cash, credit card, or debit card.

Calculate cash payments and change automatically.

Confirm or cancel orders.

Generate and save order receipts.

🎨 My Personal Touch
Animated pizza preparation startup screen using Java Swing.

Colorful console menus using ANSI color codes.

Emojis to create a friendly and interactive experience.

Formatted shopping cart with clear pricing.

Payment method selection and automatic change calculation.

One of my favorite features is the animated loading screen, where customers can watch a pizza come together before entering the ordering menu.

💻 Technologies and Java Concepts

Technology or Concept

How I Used It

Java 17

Application development

IntelliJ IDEA

Development environment

Maven

Project management

Encapsulation

Private fields, getters, and setters

Inheritance

Topping classes and signature pizzas

Abstraction

Product interface and PizzaTopping abstract class

Polymorphism

Managing different products through one common type

ArrayList

Managing products, toppings, and drink flavors

Streams

Price calculations and displaying collections

Generics

Creating reusable selection methods

Lambda Expressions

Processing collections and customer selections

Functional Interfaces

BiFunction, Consumer, Supplier, and Function

Java Swing

Animated startup screen

File Handling

Receipt generation

Git and GitHub

Version control and project organization

🏗️ Project Structure

Class

Responsibility

Main

Starts the application

Product

Defines common product behavior

Pizza

Manages pizza customization and pricing

PizzaTopping

Abstract parent class for toppings

MeatTopping

Calculates meat topping prices

CheeseTopping

Calculates cheese topping prices

RegularTopping

Manages regular toppings

Drink

Manages drink customization and pricing

GarlicKnots

Manages quantity and pricing

Margherita

Creates a signature pizza

Veggie

Creates a vegetarian signature pizza

Order

Manages products, tax, and order totals

RecieptFileManager

Intended to manage receipt generation

pizzaUserInterface

Handles customer interaction

PizzaLoadingScreen

Displays the startup animation

🛒 Application Workflow

Launch the animated startup screen.

Start a new order.

Customize a pizza or select a signature pizza.

Add drinks and garlic knots.

Review the shopping cart.

Proceed to checkout.

Select For Here or To Go.

Choose a payment method.

Confirm the order.

Generate a receipt and return to the home screen.

⭐ Interesting Piece of Code

One of the most interesting parts of my project is the generic topping selection method.

Instead of writing separate selection logic for meat, cheese, and regular toppings, I created a reusable generic method using BiFunction and constructor references.

This helped me understand how generics, inheritance, functional interfaces, and polymorphism can work together to reduce code duplication.

📋 Project Planning

I broke the assignment into smaller tasks and organized them using a GitHub Project Board. I started by designing my classes and their relationships, then implemented the business logic, user interface, and additional features.

View My Project Board

🚀 How to Run

Install Java JDK 17 and IntelliJ IDEA.

Clone this repository:


   ```bash
   git clone https://github.com/fbsrat/Axum-Slice-Pizza.git
   ```

Open the project in IntelliJ IDEA.

Load the Maven project.

Ensure all required Java classes are present.

Open Main.java and click Run.

Enjoy the Axum-Slice Pizza ordering experience!

🌱 What I Learned

This project helped me move beyond understanding Java concepts individually and start applying them together in a complete application.

One of my biggest learning experiences was figuring out how to separate responsibilities into different classes and connect them using object-oriented programming. I also challenged myself to use streams, generics, lambda expressions, and functional interfaces to make my code more reusable.

Building this application gave me an opportunity to practice problem-solving, creativity, debugging, and software development.

🔮 Future Improvements

Full graphical user interface.

Customer loyalty and reward system.

Discount and promotional codes.

Database integration.

Order history and sales reports.

Online ordering system.

Developed with creativity, curiosity, and a passion for learning Java.

<img width="1326" height="894" alt="Screenshot (119)" src="https://github.com/user-attachments/assets/e05a5c1f-04a3-45c0-92de-475511de8450" />

🍕 Axum-Slice Pizza — Fresh Taste. 

Thank you for visiting my project! ❤️

