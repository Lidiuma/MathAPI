/*
 * Copyright (c) 2026 Xasmedy
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.lidiuma.math.api.matrix;

/// Specialized [Matrix3] interface for 2D operations.
/// @param <N> the numeric type (e.g., [Integer], [Double]).
public interface Affine2<N> extends Matrix3<N> { // TODO Affine2 -> Matrix2x3

    /// Row 2, Column 0 accessor.
    /// @return Always returns 0.
    @Override
    N m20();

    /// Row 2, Column 1 accessor.
    /// @return Always returns 0.
    @Override
    N m21();

    /// Row 2, Column 2 accessor.
    /// @return Always returns 1.
    @Override
    N m22();

    /// Factory for creating instances of [A] using a row-major view.
    @FunctionalInterface
    interface Factory<A extends Affine2<N>, N> {
        /// @return an instance of [A].
        A create(
                N m00, N m01, N m02,
                N m10, N m11, N m12
        );
    }
}
