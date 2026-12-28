import { UserResponse } from '../../../core/modules/users/models/user-response.model';
import { TokenResponse } from './token.model';

export interface AuthResponse {
  usuario: UserResponse;
  tokenResponse: TokenResponse;
}
