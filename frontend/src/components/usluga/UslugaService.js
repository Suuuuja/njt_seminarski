import api from "../../api";

const UslugaService = {
  getAll() {
    return api.get("/usluge");
  },
  create(dto) {
    return api.post("/usluge", dto);
  },
  update(id, dto) {
    return api.put(`/usluge/${id}`, dto);
  },
  delete(id) {
    return api.delete(`/usluge/${id}`);
  },
  search(keyword) {
    return api.get(`/usluge/search`, {
      params: { keyword },
    });
  },
};

export default UslugaService;
