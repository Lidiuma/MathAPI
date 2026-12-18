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

import org.lidiuma.math.api.matrix.SquareMatrix;
import org.lidiuma.math.api.vector.Vector;

/// Common operations for Affine matrices.
public interface AffineOps<
        A extends SquareMatrix<N>,
        V extends Vector<N>,
        N> extends SquareMatrixOps<A, V, N> {

    /// Creates a translation affine matrix from the provided translation.
    /// @param translation how much translation to apply.
    /// @return the translation matrix.
    A fromTranslation(V translation);

    @Override
    A fromScale(V scale);

    @Override
    A identity();

    @Override
    A zero();

    @Override
    A one();

    @Override
    N determinant(A affine);

    @Override
    A inverse(A affine) throws ArithmeticException;

    @Override
    A normalMatrix(A affine) throws ArithmeticException;

    @Override
    boolean isSingular(A affine);

    @Override
    A transpose(A affine);

    @Override
    A add(A affine1, A affine2);

    @Override
    A subtract(A affine1, A affine2);

    @Override
    A multiply(A affine, N scalar);

    @Override
    V multiply(A affine, V vector);

    @Override
    A multiply(A affine1, A affine2);

    @Override
    A divide(A affine1, A affine2) throws ArithmeticException;

    @Override
    A remainder(A affine1, A affine2);

    @Override
    A negated(A affine);
}
