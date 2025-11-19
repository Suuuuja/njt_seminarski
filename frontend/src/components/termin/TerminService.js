import api from "../../api";

const TerminService = {
  getAll: () => api.get("/termini"),
  searchByPacijent: (ime) => api.get(`/termini/search?ime=${ime}`),
  getById: (id) => api.get(`/termini/${id}`),
  deleteById: (id) => api.delete(`/termini/${id}`),
  update: (id, data) => api.put(`/termini/${id}`, data),
};

export default TerminService;
