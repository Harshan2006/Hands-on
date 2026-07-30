function UserGreeting() {
  return (
    <div>
      <h1>Welcome back</h1>

      <h3>Book Your Flight</h3>

      <table border="1" cellPadding="10">
        <thead>
          <tr>
            <th>Flight</th>
            <th>From</th>
            <th>To</th>
            <th>Time</th>
            <th>Status</th>
          </tr>
        </thead>

        <tbody>
          <tr>
            <td>AI101</td>
            <td>Chennai</td>
            <td>Delhi</td>
            <td>09:00 AM</td>
            <td>
              <button>Book</button>
            </td>
          </tr>

          <tr>
            <td>AI202</td>
            <td>Bangalore</td>
            <td>Mumbai</td>
            <td>01:30 PM</td>
            <td>
              <button>Book</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  );
}

export default UserGreeting;