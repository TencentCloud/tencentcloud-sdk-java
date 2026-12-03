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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateSecurityTypes extends AbstractModel {

    /**
    * 安全规范列表（覆盖更新；空数组 = 显式清空）；取值范围：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA
    */
    @SerializedName("SecurityTypes")
    @Expose
    private String [] SecurityTypes;

    /**
     * Get 安全规范列表（覆盖更新；空数组 = 显式清空）；取值范围：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA 
     * @return SecurityTypes 安全规范列表（覆盖更新；空数组 = 显式清空）；取值范围：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA
     */
    public String [] getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set 安全规范列表（覆盖更新；空数组 = 显式清空）；取值范围：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA
     * @param SecurityTypes 安全规范列表（覆盖更新；空数组 = 显式清空）；取值范围：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA
     */
    public void setSecurityTypes(String [] SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    public UpdateSecurityTypes() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateSecurityTypes(UpdateSecurityTypes source) {
        if (source.SecurityTypes != null) {
            this.SecurityTypes = new String[source.SecurityTypes.length];
            for (int i = 0; i < source.SecurityTypes.length; i++) {
                this.SecurityTypes[i] = new String(source.SecurityTypes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SecurityTypes.", this.SecurityTypes);

    }
}

