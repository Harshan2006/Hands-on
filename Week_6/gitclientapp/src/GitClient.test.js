import axios from "axios";
import GitClient from "./GitClient";

jest.mock("axios");

describe("Git Client Tests", () => {
  test("should return repository names for techiesyed", async () => {
    const mockData = {
      data: [
        { name: "RepoOne" },
        { name: "RepoTwo" },
        { name: "RepoThree" },
      ],
    };

    axios.get.mockResolvedValue(mockData);

    const repos = await GitClient.getRepositories("techiesyed");

    expect(axios.get).toHaveBeenCalledWith(
      "https://api.github.com/users/techiesyed/repos"
    );

    expect(repos).toEqual([
      "RepoOne",
      "RepoTwo",
      "RepoThree",
    ]);
  });
});