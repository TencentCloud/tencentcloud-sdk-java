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
package com.tencentcloudapi.mna.v20210119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SlotNetInfo extends AbstractModel {

    /**
    * <p>网卡名</p>
    */
    @SerializedName("NetInfoName")
    @Expose
    private String NetInfoName;

    /**
    * <p>公网IP</p>
    */
    @SerializedName("PublicIP")
    @Expose
    private String PublicIP;

    /**
    * <p>指标数据</p>
    */
    @SerializedName("Current")
    @Expose
    private Float Current;

    /**
     * Get <p>网卡名</p> 
     * @return NetInfoName <p>网卡名</p>
     */
    public String getNetInfoName() {
        return this.NetInfoName;
    }

    /**
     * Set <p>网卡名</p>
     * @param NetInfoName <p>网卡名</p>
     */
    public void setNetInfoName(String NetInfoName) {
        this.NetInfoName = NetInfoName;
    }

    /**
     * Get <p>公网IP</p> 
     * @return PublicIP <p>公网IP</p>
     */
    public String getPublicIP() {
        return this.PublicIP;
    }

    /**
     * Set <p>公网IP</p>
     * @param PublicIP <p>公网IP</p>
     */
    public void setPublicIP(String PublicIP) {
        this.PublicIP = PublicIP;
    }

    /**
     * Get <p>指标数据</p> 
     * @return Current <p>指标数据</p>
     */
    public Float getCurrent() {
        return this.Current;
    }

    /**
     * Set <p>指标数据</p>
     * @param Current <p>指标数据</p>
     */
    public void setCurrent(Float Current) {
        this.Current = Current;
    }

    public SlotNetInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SlotNetInfo(SlotNetInfo source) {
        if (source.NetInfoName != null) {
            this.NetInfoName = new String(source.NetInfoName);
        }
        if (source.PublicIP != null) {
            this.PublicIP = new String(source.PublicIP);
        }
        if (source.Current != null) {
            this.Current = new Float(source.Current);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NetInfoName", this.NetInfoName);
        this.setParamSimple(map, prefix + "PublicIP", this.PublicIP);
        this.setParamSimple(map, prefix + "Current", this.Current);

    }
}

