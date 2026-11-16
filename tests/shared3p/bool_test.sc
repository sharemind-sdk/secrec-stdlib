/*
 * Copyright (C) 2026 Cybernetica
 *
 * Research/Commercial License Usage
 * Licensees holding a valid Research License or Commercial License
 * for the Software may use this file according to the written
 * agreement between you and Cybernetica.
 *
 * GNU Lesser General Public License Usage
 * Alternatively, this file may be used under the terms of the GNU Lesser
 * General Public License version 3 as published by the Free Software
 * Foundation and appearing in the file LICENSE.LGPLv3 included in the
 * packaging of this file.  Please review the following information to
 * ensure the GNU Lesser General Public License version 3 requirements
 * will be met: http://www.gnu.org/licenses/lgpl-3.0.html.
 *
 * For further information, please contact us at sharemind@cyber.ee.
 */

import stdlib;
import shared3p;
import test_utility;

domain pd_shared3p shared3p;

bool any_test() {
    pd_shared3p bool[[1]] x(10) = false;

    if (declassify(any(x))) {
        return false;
    }

    x[1] = true;
    if (!declassify(any(x))) {
        return false;
    }

    pd_shared3p bool[[1]] y(5) = true;
    if (!declassify(any(y))) {
        return false;
    }

    return true;
}

bool all_test() {
    pd_shared3p bool[[1]] x(10) = false;

    if (declassify(all(x))) {
        return false;
    }

    x[1] = true;
    if (declassify(all(x))) {
        return false;
    }

    pd_shared3p bool[[1]] y(5) = true;
    if (!declassify(all(y))) {
        return false;
    }

    return true;
}

bool sum_test() {
    pd_shared3p bool[[1]] x(10) = false;

    if (declassify(sum(x)) != 0) {
        return false;
    }

    x[1] = true;
    if (declassify(sum(x)) != 1) {
        return false;
    }

    x[:] = true;
    if (declassify(sum(x)) != 10) {
        return false;
    }

    return true;
}

bool choose_test() {
    pd_shared3p xor_uint32[[1]] x = {11, 22, 33, 44, 55};
    pd_shared3p xor_uint32[[1]] y = {999, 888, 777, 666, 555};

    pd_shared3p bool[[1]] b = {true, false, true, true, false};
    uint32[[1]] res = declassify(choose(b, x, y));
    uint32[[1]] expected = {11, 888, 33, 44, 555};

    return all(res == expected);
}

void main(){
    test("[bool] any", any_test());
    test("[bool] all", all_test());
    test("[bool] sum", sum_test());
    test("[bool] choose", choose_test());

    test_report();
}
