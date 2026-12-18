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

import org.lidiuma.math.api.matrix.Affine3;
import org.lidiuma.math.api.matrix.Matrix3;
import org.lidiuma.math.api.vector.Vector3;

/// Operations for [Affine3], specialized for 3D transformation.
public interface Affine3Ops<
        A3 extends Affine3<N>,
        M3 extends Matrix3<N>,
        V3 extends Vector3<N>,
        N> extends AffineOps<A3, V3, N> {

    /* ======== Factory methods ======== */

    /// Constructs [A3] using the provided scalars.
    A3 of(N m00, N m01, N m02, N m03,
          N m10, N m11, N m12, N m13,
          N m20, N m21, N m22, N m23);

    /// Constructs [A3] using the provided linear part [M3] and translation part [V3].
    A3 of(M3 matrix3, V3 translation);

    A3 of(V3 translation, V3 scale);

    /// Creates [A3] from the provided columns.
    /// @param column0 assigning `m00 = x, m10 = y, m20 = z`, linear part.
    /// @param column1 assigning `m01 = x, m11 = y, m21 = z`, linear part.
    /// @param column2 assigning `m02 = x, m12 = y, m22 = z`, linear part.
    /// @param column3 assigning `m03 = x, m13 = y, m23 = z`, translation part.
    /// @return [A3] created from the given columns.
    A3 fromColumns(V3 column0, V3 column1, V3 column2, V3 column3);

    @Override
    A3 fromTranslation(V3 translation);

    @Override
    A3 fromScale(V3 scale);

    @Override
    A3 identity();

    @Override
    A3 zero();

    @Override
    A3 one();

    /* ======== Getters ======== */

    /// Extracts the linear part [M3] from [A3].
    /// @return the linear [M3] part of this affine matrix.
    M3 matrix3(A3 affine);

    /// Extracts the translation part [V3] from [A3].
    /// @return the translation [V3] part of this affine matrix.
    V3 translation(A3 affine);

    /// Extracts the first column as a [V3] from [A3].
    /// @return a [V3] having assigned `x = m00, y = m10, z = m20`.
    V3 column0(A3 affine);

    /// Extracts the second column as a [V3] from [A3].
    /// @return a [V3] having assigned `x = m01, y = m11, z = m21`.
    V3 column1(A3 affine);

    /// Extracts the third column as a [V3] from [A3].
    /// @return a [V3] having assigned `x = m02, y = m12, z = m22`.
    V3 column2(A3 affine);

    /// Extracts the fourth column as a [V3] from [A3]. Equivalent to [#translation(A3)].
    /// @return a [V3] having assigned `x = m03, y = m13, z = m23`.
    V3 column3(A3 affine);

    /* ======== Operations ======== */

    /// Transposes the 3x3 sub-matrix (linear part) of this affine matrix, ignoring the translation part.
    /// @return the transposed affine matrix.
    @Override
    A3 transpose(A3 affine);

    @Override
    N determinant(A3 affine);

    @Override
    A3 inverse(A3 affine) throws ArithmeticException;

    @Override
    A3 normalMatrix(A3 affine) throws ArithmeticException;

    @Override
    boolean isSingular(A3 affine);

    @Override
    A3 add(A3 affine1, A3 affine2);

    @Override
    A3 subtract(A3 affine1, A3 affine2);

    @Override
    A3 multiply(A3 affine, N scalar);

    @Override
    V3 multiply(A3 affine, V3 vector);

    @Override
    A3 multiply(A3 affine1, A3 affine2);

    @Override
    A3 divide(A3 affine1, A3 affine2) throws ArithmeticException;

    @Override
    A3 remainder(A3 affine1, A3 affine2);

    @Override
    A3 negated(A3 affine);
}
