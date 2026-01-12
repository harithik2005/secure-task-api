import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/api";
import { logout } from "../utils/auth";

const Dashboard = () => {
  const navigate = useNavigate();

  const [tasks, setTasks] = useState([]);
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [editingId, setEditingId] = useState(null); // ✅ FIXED LOCATION
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  // 🔐 Fetch tasks
  const fetchTasks = async () => {
    try {
      const res = await api.get("/tasks");
      setTasks(res.data);
    } catch {
      setError("Failed to load tasks");
    }
  };

  useEffect(() => {
    fetchTasks();
  }, []);

  // ➕ CREATE / ✏️ UPDATE
  const createTask = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError("");

    try {
      if (editingId) {
        const res = await api.put(`/tasks/${editingId}`, {
          title,
          description,
        });

        setTasks(tasks.map((t) => (t.id === editingId ? res.data : t)));
        setEditingId(null);
      } else {
        const res = await api.post("/tasks", { title, description });
        setTasks([...tasks, res.data]);
      }

      setTitle("");
      setDescription("");
    } catch {
      setError("Failed to save task");
    } finally {
      setLoading(false);
    }
  };

  // ❌ DELETE
  const deleteTask = async (id) => {
    try {
      await api.delete(`/tasks/${id}`);
      setTasks(tasks.filter((t) => t.id !== id));
    } catch {
      setError("Failed to delete task");
    }
  };

  // ✏️ EDIT
  const startEdit = (task) => {
    setEditingId(task.id);
    setTitle(task.title);
    setDescription(task.description);
  };

  // 🚪 LOGOUT
  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <div style={styles.page}>
      <div style={styles.container}>
        <header style={styles.header}>
          <h2>SecureTask Dashboard</h2>
          <button onClick={handleLogout} style={styles.logout}>
            Logout
          </button>
        </header>

        <form onSubmit={createTask} style={styles.form}>
          <input
            placeholder="Task title"
            value={title}
            onChange={(e) => setTitle(e.target.value)}
            required
            style={styles.input}
          />
          <textarea
            placeholder="Task description"
            value={description}
            onChange={(e) => setDescription(e.target.value)}
            style={styles.textarea}
          />
          <button disabled={loading} style={styles.addBtn}>
            {loading ? "Saving..." : editingId ? "Update Task" : "Add Task"}
          </button>
        </form>

        {error && <p style={styles.error}>{error}</p>}

        <div style={styles.taskList}>
          {tasks.length === 0 ? (
            <p style={styles.empty}>No tasks yet</p>
          ) : (
            tasks.map((task) => (
              <div key={task.id} style={styles.task}>
                <div>
                  <h4>{task.title}</h4>
                  <p>{task.description}</p>
                </div>

                <div style={{ display: "flex", gap: "10px" }}>
                  <button onClick={() => startEdit(task)} style={styles.edit}>
                    Edit
                  </button>

                  <button
                    onClick={() => deleteTask(task.id)}
                    style={styles.delete}
                  >
                    ✕
                  </button>
                </div>
              </div>
            ))
          )}
        </div>
      </div>
    </div>
  );
};

export default Dashboard;

/* ================= STYLES ================= */

const styles = {
  page: {
    minHeight: "100vh",
    background: "linear-gradient(135deg,#0f2027,#203a43,#2c5364)",
    display: "flex",
    justifyContent: "center",
    padding: "40px 16px",
    color: "#fff",
  },
  container: {
    width: "100%",
    maxWidth: "700px",
    background: "#1e293b",
    borderRadius: "14px",
    padding: "24px",
    boxShadow: "0 20px 40px rgba(0,0,0,0.4)",
  },
  header: {
    display: "flex",
    justifyContent: "space-between",
    alignItems: "center",
    marginBottom: "20px",
  },
  logout: {
    background: "#ef4444",
    border: "none",
    padding: "8px 14px",
    borderRadius: "8px",
    color: "#fff",
    cursor: "pointer",
  },
  form: {
    display: "flex",
    flexDirection: "column",
    gap: "10px",
    marginBottom: "20px",
  },
  input: {
    padding: "12px",
    borderRadius: "8px",
    border: "1px solid #334155",
    background: "#0f172a",
    color: "#fff",
  },
  textarea: {
    padding: "12px",
    borderRadius: "8px",
    border: "1px solid #334155",
    background: "#0f172a",
    color: "#fff",
    resize: "none",
  },
  addBtn: {
    background: "#38bdf8",
    border: "none",
    padding: "12px",
    borderRadius: "8px",
    fontWeight: "bold",
    cursor: "pointer",
  },
  taskList: {
    display: "flex",
    flexDirection: "column",
    gap: "12px",
  },
  task: {
    background: "#0f172a",
    padding: "14px",
    borderRadius: "10px",
    display: "flex",
    justifyContent: "space-between",
    alignItems: "center",
  },
  delete: {
    background: "transparent",
    border: "none",
    color: "#f87171",
    fontSize: "18px",
    cursor: "pointer",
  },
  edit: {
    background: "#facc15",
    border: "none",
    padding: "6px 10px",
    borderRadius: "6px",
    cursor: "pointer",
  },
  error: {
    color: "#f87171",
    marginBottom: "10px",
  },
  empty: {
    textAlign: "center",
    opacity: 0.7,
  },
};
