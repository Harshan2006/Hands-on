import { useState } from "react";

function Register() {
  const [form, setForm] = useState({
    name: "",
    email: "",
    password: "",
  });

  const [errors, setErrors] = useState({});

  const validate = () => {
    let tempErrors = {};

    if (form.name.length < 5) {
      tempErrors.name = "Name must contain at least 5 characters.";
    }

    if (!(form.email.includes("@") && form.email.includes("."))) {
      tempErrors.email = "Enter a valid email address.";
    }

    if (form.password.length < 8) {
      tempErrors.password = "Password must contain at least 8 characters.";
    }

    setErrors(tempErrors);

    return Object.keys(tempErrors).length === 0;
  };

  const handleChange = (event) => {
    setForm({
      ...form,
      [event.target.name]: event.target.value,
    });
  };

  const handleSubmit = (event) => {
    event.preventDefault();

    if (validate()) {
      alert("Registration Successful!");
      setForm({
        name: "",
        email: "",
        password: "",
      });
      setErrors({});
    }
  };

  return (
    <div style={{ margin: "30px" }}>
      <h2>Mail Registration Form</h2>

      <form onSubmit={handleSubmit}>
        <div>
          <label>Name</label>
          <br />
          <input
            type="text"
            name="name"
            value={form.name}
            onChange={handleChange}
          />
          <div style={{ color: "red" }}>{errors.name}</div>
        </div>

        <br />

        <div>
          <label>Email</label>
          <br />
          <input
            type="text"
            name="email"
            value={form.email}
            onChange={handleChange}
          />
          <div style={{ color: "red" }}>{errors.email}</div>
        </div>

        <br />

        <div>
          <label>Password</label>
          <br />
          <input
            type="password"
            name="password"
            value={form.password}
            onChange={handleChange}
          />
          <div style={{ color: "red" }}>{errors.password}</div>
        </div>

        <br />

        <button type="submit">Register</button>
      </form>
    </div>
  );
}

export default Register;