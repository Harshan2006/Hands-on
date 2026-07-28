function ListofPlayers() {
  const players = [
    { name: "Virat", score: 95 },
    { name: "Rohit", score: 82 },
    { name: "Gill", score: 75 },
    { name: "Rahul", score: 68 },
    { name: "Pant", score: 91 },
    { name: "Hardik", score: 65 },
    { name: "Jadeja", score: 72 },
    { name: "Ashwin", score: 60 },
    { name: "Shami", score: 55 },
    { name: "Bumrah", score: 88 },
    { name: "Siraj", score: 62 }
  ];

  return (
    <div>
      <h2>List of Players</h2>

      <table border="1" cellPadding="8">
        <thead>
          <tr>
            <th>Name</th>
            <th>Score</th>
          </tr>
        </thead>

        <tbody>
          {players.map((player, index) => (
            <tr key={index}>
              <td>{player.name}</td>
              <td>{player.score}</td>
            </tr>
          ))}
        </tbody>
      </table>

      <h2>Players with Score Below 70</h2>

      <ul>
        {players
          .filter((player) => player.score < 70)
          .map((player, index) => (
            <li key={index}>
              {player.name} - {player.score}
            </li>
          ))}
      </ul>
    </div>
  );
}

export default ListofPlayers;