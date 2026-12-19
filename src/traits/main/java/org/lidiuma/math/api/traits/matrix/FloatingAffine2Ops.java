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
import org.lidiuma.math.api.rotation.Angle;
import org.lidiuma.math.api.traits.vector.VectorOps;
import org.lidiuma.math.api.vector.Vector2;

public interface FloatingAffine2Ops<
        A2 extends Affine2<N>,
        M2 extends Matrix2<N>,
        V2 extends Vector2<N>,
        R extends Angle<N>,
        N> extends Affine2Ops<A2, M2, V2, N>, FloatingSquareMatrixOps<A2, V2, R, N> {

    /* ======== Factory methods ======== */

    @Override
    A2 of(N m00, N m01, N m02,
          N m10, N m11, N m12
    );

    @Override
    A2 of(M2 matrix2, V2 translation);

    /// Constructs a `T * R * S` affine matrix.
    A2 of(V2 translation, R rotation, V2 scale);

    @Override
    A2 of(R rotation, V2 scale);

    @Override
    A2 fromColumns(V2 column0, V2 column1, V2 column2);

    @Override
    A2 fromTranslation(V2 translation);

    @Override
    A2 fromRotation(R rotation);

    @Override
    A2 fromScale(V2 scale);

    @Override
    A2 identity();

    @Override
    A2 zero();

    @Override
    A2 one();

    /* ======== Getters ======== */

    @Override
    M2 matrix2(A2 affine);

    @Override
    V2 translation(A2 affine);

    @Override
    V2 column0(A2 affine);

    @Override
    V2 column1(A2 affine);

    @Override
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
