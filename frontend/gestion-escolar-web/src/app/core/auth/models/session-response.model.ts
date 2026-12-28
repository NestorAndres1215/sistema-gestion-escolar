import { StateEnum } from "../constants/state.enum";

export interface SessionResponse {
  id: string;
  device: string;
  ip: string;
  userAgent: string;
  status: StateEnum;
  createdAt: string;
  expiresAt: string;
  lastActivity: string;
  revokedAt: string | null;
}