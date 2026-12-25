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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class IntranetConfigOut extends AbstractModel {

    /**
    * <p>是否固定内网 IP</p>
    */
    @SerializedName("IpFixed")
    @Expose
    private String IpFixed;

    /**
    * <p>若已启用固定内网IP，则该字段返回使用的IP列表</p>
    */
    @SerializedName("IpAddress")
    @Expose
    private String [] IpAddress;

    /**
     * Get <p>是否固定内网 IP</p> 
     * @return IpFixed <p>是否固定内网 IP</p>
     */
    public String getIpFixed() {
        return this.IpFixed;
    }

    /**
     * Set <p>是否固定内网 IP</p>
     * @param IpFixed <p>是否固定内网 IP</p>
     */
    public void setIpFixed(String IpFixed) {
        this.IpFixed = IpFixed;
    }

    /**
     * Get <p>若已启用固定内网IP，则该字段返回使用的IP列表</p> 
     * @return IpAddress <p>若已启用固定内网IP，则该字段返回使用的IP列表</p>
     */
    public String [] getIpAddress() {
        return this.IpAddress;
    }

    /**
     * Set <p>若已启用固定内网IP，则该字段返回使用的IP列表</p>
     * @param IpAddress <p>若已启用固定内网IP，则该字段返回使用的IP列表</p>
     */
    public void setIpAddress(String [] IpAddress) {
        this.IpAddress = IpAddress;
    }

    public IntranetConfigOut() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public IntranetConfigOut(IntranetConfigOut source) {
        if (source.IpFixed != null) {
            this.IpFixed = new String(source.IpFixed);
        }
        if (source.IpAddress != null) {
            this.IpAddress = new String[source.IpAddress.length];
            for (int i = 0; i < source.IpAddress.length; i++) {
                this.IpAddress[i] = new String(source.IpAddress[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "IpFixed", this.IpFixed);
        this.setParamArraySimple(map, prefix + "IpAddress.", this.IpAddress);

    }
}

