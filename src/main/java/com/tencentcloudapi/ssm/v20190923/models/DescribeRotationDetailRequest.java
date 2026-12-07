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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeRotationDetailRequest extends AbstractModel {

    /**
    * <p>指定需要获取凭据轮转详细信息的凭据名称。</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的凭据；查询其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p>
    */
    @SerializedName("OwnerUin")
    @Expose
    private String OwnerUin;

    /**
     * Get <p>指定需要获取凭据轮转详细信息的凭据名称。</p> 
     * @return SecretName <p>指定需要获取凭据轮转详细信息的凭据名称。</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>指定需要获取凭据轮转详细信息的凭据名称。</p>
     * @param SecretName <p>指定需要获取凭据轮转详细信息的凭据名称。</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的凭据；查询其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p> 
     * @return OwnerUin <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的凭据；查询其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p>
     */
    public String getOwnerUin() {
        return this.OwnerUin;
    }

    /**
     * Set <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的凭据；查询其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p>
     * @param OwnerUin <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的凭据；查询其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p>
     */
    public void setOwnerUin(String OwnerUin) {
        this.OwnerUin = OwnerUin;
    }

    public DescribeRotationDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRotationDetailRequest(DescribeRotationDetailRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.OwnerUin != null) {
            this.OwnerUin = new String(source.OwnerUin);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecretName", this.SecretName);
        this.setParamSimple(map, prefix + "OwnerUin", this.OwnerUin);

    }
}

