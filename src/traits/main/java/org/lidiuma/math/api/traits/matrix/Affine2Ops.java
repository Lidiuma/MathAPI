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

import org.lidiuma.math.api.matrix.Affine2;
import org.lidiuma.math.api.matrix.Matrix2;
import org.lidiuma.math.api.traits.vector.VectorOps;
import org.lidiuma.math.api.vector.Vector2;

/// Operations for [Affine2], specialized for 2D transformation.
public interface Affine2Ops<
        A2 extends Affine2<N>,
        M2 extends Matrix2<N>,
        V2 extends Vector2<N>,
        N> extends AffineOps<A2, V2, N> {

    /* ======== Factory methods ======== */
    
    /// Constructs [A2] using the provided scalars.
    A2 of(N m00, N m01, N m02,
          N m10, N m11, N m12);

    /// Constructs [A2] using the provided linear part [M2] and translation part [V2].
    A2 of(M2 matrix2, V2 translation);

    /// Creates [A2] from the provided columns.
    /// @param column0 assigning `m00 = x, m10 = y`, linear part.
    /// @param column1 assigning `m01 = x, m11 = y`, linear part.
    /// @param column2 assigning `m02 = x, m12 = y`, translation part.
    /// @return [A2] created from the given columns.
    A2 fromColumns(V2 column0, V2 column1, V2 column2);

    @Override
    A2 fromTranslation(V2 translation);

    @Override
    A2 fromScale(V2 scale);

    @Override
    A2 identity();

    @Override
    A2 zero();

    @Override
    A2 one();

    /* ======== Getters ======== */

    /// Extracts the linear part [M2] from [A2].
    /// @return the linear [M2] part of this affine matrix.
    M2 matrix2(A2 affine);

    /// Extracts the translation part [V2] from [A2].
    /// @return the translation [V2] part of this affine matrix.
    V2 translation(A2 affine);

    /// Extracts the first column as a [V2] from [A2].
    /// @return a [V2] having assigned `x = m00, y = m10`.
    V2 column0(A2 affine);

    /// Extracts the second column as a [V2] from [A2].
    /// @return a [V2] having assigned `x = m01, y = m11`.
    V2 column1(A2 affine);

    /// Extracts the third column as a [V2] from [A2]. Equivalent to [#translation(A2)].
    /// @return a [V2] having assigned `x = m02, y = m12`.
    V2 column2(A2 affine);

    /* ======== Operations ======== */

    @Override
    N determinant(A2 affine);

    @Override
    A2 inverse(A2 affine) throws ArithmeticException;

    @Override
    A2 normalMatrix(A2 affine) throws ArithmeticException;

    @Override
    boolean isSingular(A2 affine);

    /// Transposes the 2x2 sub-matrix (linear part) of this affine matrix, ignoring the translation part.
    /// @return the transposed affine matrix.
    @Override
    A2 transpose(A2 affine);

    @Override
    A2 add(A2 affine1, A2 affine2);

    @Override
    A2 subtract(A2 affine1, A2 affine2);

    @Override
    A2 multiply(A2 affine, N scalar);

    @Override
    V2 multiply(A2 affine, V2 vector);

    @Override
    A2 multiply(A2 affine1, A2 affine2);

    @Override
    A2 divide(A2 affine1, A2 affine2) throws ArithmeticException;

    @Override
    A2 remainder(A2 affine1, A2 affine2);

    @Override
    A2 negated(A2 affine);

    @Override
    VectorOps<V2, N> vectorOps();
}
