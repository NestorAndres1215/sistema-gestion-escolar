import { UserResponse } from '../../users/models/user-response';
import { TokenResponse } from './token-response';

export interface AuthResponse {
  usuario: UserResponse;
  tokenResponse: TokenResponse;
}
