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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AccountInfo extends AbstractModel {

    /**
    * <p>账号名</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>可登录主机，% 表示不限制来源</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>账号状态。取值：normal-正常、locked-已锁定（锁定后禁止登录，账号保留）</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
     * Get <p>账号名</p> 
     * @return Name <p>账号名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>账号名</p>
     * @param Name <p>账号名</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>可登录主机，% 表示不限制来源</p> 
     * @return Host <p>可登录主机，% 表示不限制来源</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>可登录主机，% 表示不限制来源</p>
     * @param Host <p>可登录主机，% 表示不限制来源</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>账号状态。取值：normal-正常、locked-已锁定（锁定后禁止登录，账号保留）</p> 
     * @return Status <p>账号状态。取值：normal-正常、locked-已锁定（锁定后禁止登录，账号保留）</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>账号状态。取值：normal-正常、locked-已锁定（锁定后禁止登录，账号保留）</p>
     * @param Status <p>账号状态。取值：normal-正常、locked-已锁定（锁定后禁止登录，账号保留）</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    public AccountInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AccountInfo(AccountInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

