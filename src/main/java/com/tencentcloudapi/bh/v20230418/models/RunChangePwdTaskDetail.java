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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RunChangePwdTaskDetail extends AbstractModel {

    /**
    * <p>资产id</p>
    */
    @SerializedName("DeviceId")
    @Expose
    private Long DeviceId;

    /**
    * <p>资产账号</p>
    */
    @SerializedName("Account")
    @Expose
    private String Account;

    /**
     * Get <p>资产id</p> 
     * @return DeviceId <p>资产id</p>
     */
    public Long getDeviceId() {
        return this.DeviceId;
    }

    /**
     * Set <p>资产id</p>
     * @param DeviceId <p>资产id</p>
     */
    public void setDeviceId(Long DeviceId) {
        this.DeviceId = DeviceId;
    }

    /**
     * Get <p>资产账号</p> 
     * @return Account <p>资产账号</p>
     */
    public String getAccount() {
        return this.Account;
    }

    /**
     * Set <p>资产账号</p>
     * @param Account <p>资产账号</p>
     */
    public void setAccount(String Account) {
        this.Account = Account;
    }

    public RunChangePwdTaskDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RunChangePwdTaskDetail(RunChangePwdTaskDetail source) {
        if (source.DeviceId != null) {
            this.DeviceId = new Long(source.DeviceId);
        }
        if (source.Account != null) {
            this.Account = new String(source.Account);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DeviceId", this.DeviceId);
        this.setParamSimple(map, prefix + "Account", this.Account);

    }
}

