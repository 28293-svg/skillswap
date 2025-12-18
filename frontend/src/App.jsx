import React, { useState, useEffect } from 'react';
import { Container, Typography, Paper, TextField, Button, Grid, Card, CardContent, Alert } from '@mui/material';
import axios from 'axios';

function App() {
  const [users, setUsers] = useState([]);
  const [trades, setTrades] = useState([]);
  const [newUser, setNewUser] = useState({ username: '', email: '', skill: '' });
  const [newTrade, setNewTrade] = useState({ user1: '', user2: '', skill1: '', skill2: '', hours1: 1, hours2: 1 });
  const [evaluation, setEvaluation] = useState(null);

  useEffect(() => {
    fetchUsers();
    fetchTrades();
  }, []);

  const fetchUsers = async () => {
    const res = await axios.get('/api/users');
    setUsers(res.data);
  };

  const fetchTrades = async () => {
    const res = await axios.get('/api/trades');
    setTrades(res.data);
  };

  const createUser = async () => {
    await axios.post('/api/users', newUser);
    setNewUser({ username: '', email: '', skill: '' });
    fetchUsers();
  };

  const createTrade = async () => {
    await axios.post('/api/trades', newTrade);
    setNewTrade({ user1: '', user2: '', skill1: '', skill2: '', hours1: 1, hours2: 1 });
    fetchTrades();
  };

  const evaluateTrade = async () => {
    const res = await axios.get(`/api/trades/evaluate?skill1=${newTrade.skill1}&skill2=${newTrade.skill2}&hours1=${newTrade.hours1}&hours2=${newTrade.hours2}`);
    setEvaluation(res.data);
  };

  return (
    <Container maxWidth="lg">
      <Typography variant="h2" gutterBottom align="center" style={{ marginTop: 20 }}>
        🔄 SkillSwap
      </Typography>
      <Typography variant="h6" gutterBottom align="center" color="textSecondary">
        Trade Skills, Not Money
      </Typography>

      {/* User Registration */}
      <Paper elevation={3} style={{ padding: 20, marginBottom: 30 }}>
        <Typography variant="h5" gutterBottom>👤 Register Your Skill</Typography>
        <Grid container spacing={2}>
          <Grid item xs={12} md={4}>
            <TextField fullWidth label="Username" value={newUser.username} 
              onChange={e => setNewUser({...newUser, username: e.target.value})} />
          </Grid>
          <Grid item xs={12} md={4}>
            <TextField fullWidth label="Email" type="email" value={newUser.email}
              onChange={e => setNewUser({...newUser, email: e.target.value})} />
          </Grid>
          <Grid item xs={12} md={4}>
            <TextField fullWidth label="Your Skill" value={newUser.skill}
              onChange={e => setNewUser({...newUser, skill: e.target.value})} />
          </Grid>
        </Grid>
        <Button variant="contained" color="primary" onClick={createUser} style={{ marginTop: 10 }}>
          Register
        </Button>
      </Paper>

      {/* Available Users */}
      <Typography variant="h5" gutterBottom>🌟 Available Traders</Typography>
      <Grid container spacing={2} style={{ marginBottom: 30 }}>
        {users.map(user => (
          <Grid item xs={12} sm={6} md={4} key={user.id}>
            <Card>
              <CardContent>
                <Typography variant="h6">{user.username}</Typography>
                <Typography color="textSecondary">Skill: {user.skill}</Typography>
                <Typography>Credits: {user.credits}</Typography>
              </CardContent>
            </Card>
          </Grid>
        ))}
      </Grid>

      {/* Trade Proposal */}
      <Paper elevation={3} style={{ padding: 20, marginBottom: 30 }}>
        <Typography variant="h5" gutterBottom>🤝 Propose a Trade</Typography>
        <Grid container spacing={2}>
          <Grid item xs={12} md={3}>
            <TextField fullWidth label="Your Name" value={newTrade.user1}
              onChange={e => setNewTrade({...newTrade, user1: e.target.value})} />
          </Grid>
          <Grid item xs={12} md={3}>
            <TextField fullWidth label="Their Name" value={newTrade.user2}
              onChange={e => setNewTrade({...newTrade, user2: e.target.value})} />
          </Grid>
          <Grid item xs={12} md={2}>
            <TextField fullWidth label="Your Skill" value={newTrade.skill1}
              onChange={e => setNewTrade({...newTrade, skill1: e.target.value})} />
          </Grid>
          <Grid item xs={12} md={2}>
            <TextField fullWidth label="Their Skill" value={newTrade.skill2}
              onChange={e => setNewTrade({...newTrade, skill2: e.target.value})} />
          </Grid>
          <Grid item xs={6} md={1}>
            <TextField fullWidth type="number" label="Hours" value={newTrade.hours1}
              onChange={e => setNewTrade({...newTrade, hours1: e.target.value})} />
          </Grid>
          <Grid item xs={6} md={1}>
            <TextField fullWidth type="number" label="Hours" value={newTrade.hours2}
              onChange={e => setNewTrade({...newTrade, hours2: e.target.value})} />
          </Grid>
        </Grid>
        <div style={{ marginTop: 10 }}>
          <Button variant="outlined" onClick={evaluateTrade} style={{ marginRight: 10 }}>
            Evaluate Fairness
          </Button>
          <Button variant="contained" color="primary" onClick={createTrade}>
            Propose Trade
          </Button>
        </div>

        {evaluation && (
          <Alert severity={evaluation.isFair ? "success" : "warning"} style={{ marginTop: 10 }}>
            <Typography><strong>Equity Score:</strong> {evaluation.equityScore.toFixed(2)}</Typography>
            <Typography>{evaluation.message}</Typography>
          </Alert>
        )}
      </Paper>

      {/* Recent Trades */}
      <Typography variant="h5" gutterBottom>📜 Recent Trades</Typography>
      <Grid container spacing={2}>
        {trades.map(trade => (
          <Grid item xs={12} key={trade.id}>
            <Card>
              <CardContent>
                <Grid container alignItems="center">
                  <Grid item xs={8}>
                    <Typography><strong>{trade.user1}</strong> offers <strong>{trade.hours1}h of {trade.skill1}</strong></Typography>
                    <Typography>↔ for ↔</Typography>
                    <Typography><strong>{trade.user2}</strong> offers <strong>{trade.hours2}h of {trade.skill2}</strong></Typography>
                  </Grid>
                  <Grid item xs={4} align="right">
                    <Button variant="contained" size="small" color={
                      trade.status === "PROPOSED" ? "warning" :
                      trade.status === "ACCEPTED" ? "info" : "success"
                    }>
                      {trade.status}
                    </Button>
                  </Grid>
                </Grid>
              </CardContent>
            </Card>
          </Grid>
        ))}
      </Grid>
    </Container>
  );
}

export default App;