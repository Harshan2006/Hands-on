function App() {
  const headingStyle = {
    color: "blue",
    textAlign: "center",
    backgroundColor: "lightgray",
    padding: "15px",
    borderRadius: "8px"
  };

  return (
    <div>
      <h1 style={headingStyle}>Welcome to JSX</h1>

      <p>
        This application demonstrates JSX syntax and inline CSS styling in
        React.
      </p>

      <h2>Features of JSX</h2>

      <ul>
        <li>JavaScript expressions inside HTML</li>
        <li>Readable syntax</li>
        <li>Supports reusable components</li>
        <li>Inline styling using objects</li>
      </ul>
    </div>
  );
}

export default App;