import api from "../../api";

const PacijentService = {
  getAll() {
    return api.get("/pacijenti");
  },
  create(dto) {
    return api.post("/pacijenti", dto);
  },
  update(id, dto) {
    return api.put(`/pacijenti/${id}`, dto);
  },
  delete(id) {
    return api.delete(`/pacijenti/${id}`);
  },
  search(keyword) {
    return api.get(`/pacijenti/search`, {
      params: { keyword },
    });
  },
};

export default PacijentService;
