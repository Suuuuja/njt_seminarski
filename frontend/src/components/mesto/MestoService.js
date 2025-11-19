import api from "../../api";

const MestoService = {
  getAll: () => api.get("/mesta"),
};

export default MestoService;

