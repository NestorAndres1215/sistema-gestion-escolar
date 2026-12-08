import { UserResponse } from '../../modules/users/models/user-response';
import { TokenResponse } from './token-response';

export interface AuthResponse {
  usuario: UserResponse;
  tokenResponse: TokenResponse;
}
