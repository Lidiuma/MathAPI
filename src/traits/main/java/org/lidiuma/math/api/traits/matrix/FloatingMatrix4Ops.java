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
import org.lidiuma.math.api.rotation.Quaternion;
import org.lidiuma.math.api.tuple.UnaryTuple2;
import org.lidiuma.math.api.vector.Vector4;

public interface FloatingMatrix4Ops<
        M extends Matrix4<N>,
        V extends Vector4<N>,
        R extends UnaryTuple2<Quaternion<N>>,
        N> extends Matrix4Ops<M, V, N>, FloatingSquareMatrixOps<M, V, R, N> {

    /* ======== Factory methods ======== */

    @Override
    M of(N m00, N m01, N m02, N m03,
         N m10, N m11, N m12, N m13,
         N m20, N m21, N m22, N m23,
         N m30, N m31, N m32, N m33
    );

    @Override
    M of(R rotation, V scale);

    @Override
    M fromColumns(V column0, V column1, V column2, V column3);

    @Override
    M fromRotation(R rotation);

    @Override
    M fromScale(V scale);

    @Override
    M identity();

    @Override
    M zero();

    @Override
    M one();

    /* ======== Getters ======== */

    @Override
    V column0(M matrix);

    @Override
    V column1(M matrix);

    @Override
    V column2(M matrix);

    @Override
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
