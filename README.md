# Thymeleaf Word Display App

This is a basic Spring Boot application using **Thymeleaf** for templating.

## ✨ What It Does

- Presents a form at [`http://localhost:8080/form`](http://localhost:8080/form) where the user can enter a word.
- After submission, the application displays the word on a new page at `/hello`.

## 🛠️ Technologies Used

- Spring Boot
- Thymeleaf
- Tailwind CSS (for styling)

## 🚀 How to Run

1. Start the Spring Boot application.
2. Visit [`http://localhost:8080/form`](http://localhost:8080/form).
3. Enter a word and submit.
4. See the word rendered dynamically on the next page.

## 📁 File Structure

- `HelloController.java` — handles form input and output rendering
- `form.html` — input form view
- `hello.html` — output display view
