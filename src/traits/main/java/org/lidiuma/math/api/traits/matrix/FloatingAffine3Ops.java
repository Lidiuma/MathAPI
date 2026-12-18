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
import org.lidiuma.math.api.rotation.Quaternion;
import org.lidiuma.math.api.vector.Vector3;

public interface FloatingAffine3Ops<
        A3 extends Affine3<N>,
        M3 extends Matrix3<N>,
        V3 extends Vector3<N>,
         R extends Quaternion<N>,
        N> extends Affine3Ops<A3, M3, V3, N>, FloatingSquareMatrixOps<A3, V3, R, N> {

    /* ======== Factory methods ======== */

    @Override
    A3 of(N m00, N m01, N m02, N m03,
          N m10, N m11, N m12, N m13,
          N m20, N m21, N m22, N m23
    );

    @Override
    A3 of(M3 matrix3, V3 translation);

    /// Constructs a `T * R * S` affine matrix.
    A3 of(V3 translation, R rotation, V3 scale);

    @Override
    A3 of(V3 translation, V3 scale);

    @Override
    A3 of(R rotation, V3 scale);

    @Override
    A3 fromColumns(V3 column0, V3 column1, V3 column2, V3 column3);

    @Override
    A3 fromTranslation(V3 translation);

    @Override
    A3 fromRotation(R rotation);

    @Override
    A3 fromScale(V3 scale);

    @Override
    A3 identity();

    @Override
    A3 zero();

    @Override
    A3 one();

    /* ======== Getters ======== */

    @Override
    M3 matrix3(A3 affine);

    @Override
    V3 translation(A3 affine);

    @Override
    V3 column0(A3 affine);

    @Override
    V3 column1(A3 affine);

    @Override
    V3 column2(A3 affine);

    @Override
    V3 column3(A3 affine);

    /* ======== Operations ======== */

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
