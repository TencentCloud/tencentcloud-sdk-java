/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CredStat extends AbstractModel {

    /**
    * <p>未托管的凭据组数（按凭据指纹去重）</p>
    */
    @SerializedName("LocalCount")
    @Expose
    private Long LocalCount;

    /**
    * <p>已托管的凭据组数（按凭据指纹去重）</p>
    */
    @SerializedName("EscrowCount")
    @Expose
    private Long EscrowCount;

    /**
     * Get <p>未托管的凭据组数（按凭据指纹去重）</p> 
     * @return LocalCount <p>未托管的凭据组数（按凭据指纹去重）</p>
     */
    public Long getLocalCount() {
        return this.LocalCount;
    }

    /**
     * Set <p>未托管的凭据组数（按凭据指纹去重）</p>
     * @param LocalCount <p>未托管的凭据组数（按凭据指纹去重）</p>
     */
    public void setLocalCount(Long LocalCount) {
        this.LocalCount = LocalCount;
    }

    /**
     * Get <p>已托管的凭据组数（按凭据指纹去重）</p> 
     * @return EscrowCount <p>已托管的凭据组数（按凭据指纹去重）</p>
     */
    public Long getEscrowCount() {
        return this.EscrowCount;
    }

    /**
     * Set <p>已托管的凭据组数（按凭据指纹去重）</p>
     * @param EscrowCount <p>已托管的凭据组数（按凭据指纹去重）</p>
     */
    public void setEscrowCount(Long EscrowCount) {
        this.EscrowCount = EscrowCount;
    }

    public CredStat() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CredStat(CredStat source) {
        if (source.LocalCount != null) {
            this.LocalCount = new Long(source.LocalCount);
        }
        if (source.EscrowCount != null) {
            this.EscrowCount = new Long(source.EscrowCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LocalCount", this.LocalCount);
        this.setParamSimple(map, prefix + "EscrowCount", this.EscrowCount);

    }
}

