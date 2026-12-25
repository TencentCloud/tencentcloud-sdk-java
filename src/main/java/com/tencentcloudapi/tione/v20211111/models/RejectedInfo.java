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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RejectedInfo extends AbstractModel {

    /**
    * CVM节点被拒绝纳管的原因类型
    */
    @SerializedName("Code")
    @Expose
    private String Code;

    /**
    * CVM节点被拒绝纳管的具体原因信息
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
     * Get CVM节点被拒绝纳管的原因类型 
     * @return Code CVM节点被拒绝纳管的原因类型
     */
    public String getCode() {
        return this.Code;
    }

    /**
     * Set CVM节点被拒绝纳管的原因类型
     * @param Code CVM节点被拒绝纳管的原因类型
     */
    public void setCode(String Code) {
        this.Code = Code;
    }

    /**
     * Get CVM节点被拒绝纳管的具体原因信息 
     * @return Reason CVM节点被拒绝纳管的具体原因信息
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set CVM节点被拒绝纳管的具体原因信息
     * @param Reason CVM节点被拒绝纳管的具体原因信息
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    public RejectedInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RejectedInfo(RejectedInfo source) {
        if (source.Code != null) {
            this.Code = new String(source.Code);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Code", this.Code);
        this.setParamSimple(map, prefix + "Reason", this.Reason);

    }
}

