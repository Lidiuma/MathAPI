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

package org.lidiuma.math.api.traits.matrix;

import org.lidiuma.math.api.matrix.Matrix4;
import org.lidiuma.math.api.vector.Vector4;

/// Operations for [Matrix4]
public interface Matrix4Ops<
        M extends Matrix4<N>,
        V extends Vector4<N>,
        N> extends SquareMatrixOps<M, V, N> {

    /* ======== Factory methods ======== */

    /// Constructs [M] using the provided scalars.
    M of(N m00, N m01, N m02, N m03,
         N m10, N m11, N m12, N m13,
         N m20, N m21, N m22, N m23,
         N m30, N m31, N m32, N m33
    );

    /// Creates [M] from the provided columns.
    /// @param column0 assigning `m00 = x, m10 = y, m20 = z, m30 = w`.
    /// @param column1 assigning `m01 = x, m11 = y, m21 = z, m31 = w`.
    /// @param column2 assigning `m02 = x, m12 = y, m22 = z, m32 = w`.
    /// @param column3 assigning `m03 = x, m13 = y, m23 = z, m33 = w`.
    /// @return [M] created from the given columns.
    M fromColumns(V column0, V column1, V column2, V column3);

    @Override
    M fromScale(V scale);

    @Override
    M identity();

    @Override
    M zero();

    @Override
    M one();

    /* ======== Getters ======== */

    /// Extracts the first column as a [V] from [M].
    /// @return a [V] having assigned `x = m00, y = m10, z = m20, w = 30`.
    V column0(M matrix);

    /// Extracts the second column as a [V] from [M].
    /// @return a [V] having assigned `x = m01, y = m11, z = m21, w = 31`.
    V column1(M matrix);

    /// Extracts the third column as a [V] from [M].
    /// @return a [V] having assigned `x = m02, y = m12, z = m22, w = 32`.
    V column2(M matrix);

    /// Extracts the fourth column as a [V] from [M].
    /// @return a [V] having assigned `x = m02, y = m12, z = m22, w = 33`.
    V column3(M matrix);

    /* ======== Operations ======== */

    @Override
    M transpose(M matrix);

    @Override
    N determinant(M matrix);

    @Override
    M inverse(M matrix) throws ArithmeticException;

    @Override
    M normalMatrix(M matrix) throws ArithmeticException;

    @Override
    boolean isSingular(M matrix);

    @Override
    M add(M matrix1, M matrix2);

    @Override
    M subtract(M matrix1, M matrix2);

    @Override
    M multiply(M matrix, N scalar);

    @Override
    V multiply(M matrix, V vector);

    @Override
    M multiply(M matrix1, M matrix2);

    @Override
    M divide(M matrix1, M matrix2) throws ArithmeticException;

    @Override
    M remainder(M matrix1, M matrix2);

    @Override
    M negated(M matrix);
}
