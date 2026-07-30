import React, { Component } from "react";
import GitClient from "./GitClient";

class App extends Component {
  state = {
    repositories: [],
  };

  async componentDidMount() {
    const repos = await GitClient.getRepositories("techiesyed");

    this.setState({
      repositories: repos,
    });
  }

  render() {
    return (
      <div style={{ margin: "30px" }}>
        <h2>GitHub Repositories</h2>

        <ul>
          {this.state.repositories.map((repo, index) => (
            <li key={index}>{repo}</li>
          ))}
        </ul>
      </div>
    );
  }
}

export default App;