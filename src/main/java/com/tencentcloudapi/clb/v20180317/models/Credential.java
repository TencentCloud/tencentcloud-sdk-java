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
package com.tencentcloudapi.clb.v20180317.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Credential extends AbstractModel {

    /**
    * <p>凭证类型</p><p>枚举值：</p><ul><li>Current： 当前凭证</li><li>Previous： 旧凭证，还在保留期内</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>凭证明文</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>Type 为 Current 时为空；Type 为 Previous 为旧凭证失效时间</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
     * Get <p>凭证类型</p><p>枚举值：</p><ul><li>Current： 当前凭证</li><li>Previous： 旧凭证，还在保留期内</li></ul> 
     * @return Type <p>凭证类型</p><p>枚举值：</p><ul><li>Current： 当前凭证</li><li>Previous： 旧凭证，还在保留期内</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>凭证类型</p><p>枚举值：</p><ul><li>Current： 当前凭证</li><li>Previous： 旧凭证，还在保留期内</li></ul>
     * @param Type <p>凭证类型</p><p>枚举值：</p><ul><li>Current： 当前凭证</li><li>Previous： 旧凭证，还在保留期内</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>凭证明文</p> 
     * @return Key <p>凭证明文</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>凭证明文</p>
     * @param Key <p>凭证明文</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>Type 为 Current 时为空；Type 为 Previous 为旧凭证失效时间</p> 
     * @return ExpireTime <p>Type 为 Current 时为空；Type 为 Previous 为旧凭证失效时间</p>
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>Type 为 Current 时为空；Type 为 Previous 为旧凭证失效时间</p>
     * @param ExpireTime <p>Type 为 Current 时为空；Type 为 Previous 为旧凭证失效时间</p>
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    public Credential() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Credential(Credential source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);

    }
}

