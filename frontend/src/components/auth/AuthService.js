import api from "../../api";

const AuthService = {
  login(credentials) {
    return api.post("/auth/login", credentials);
  },
};

export default AuthService;
