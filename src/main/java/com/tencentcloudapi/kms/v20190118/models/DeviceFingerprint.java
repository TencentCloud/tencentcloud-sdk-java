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
package com.tencentcloudapi.kms.v20190118.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeviceFingerprint extends AbstractModel {

    /**
    * <p>指纹信息，由设备指纹采集工具采集获得，格式满足正则表达式：^[0-9a-f]{8}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{16}$</p>
    */
    @SerializedName("Identity")
    @Expose
    private String Identity;

    /**
    * <p>描述信息，如：IP，设备名称等，最大1024字节</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
     * Get <p>指纹信息，由设备指纹采集工具采集获得，格式满足正则表达式：^[0-9a-f]{8}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{16}$</p> 
     * @return Identity <p>指纹信息，由设备指纹采集工具采集获得，格式满足正则表达式：^[0-9a-f]{8}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{16}$</p>
     */
    public String getIdentity() {
        return this.Identity;
    }

    /**
     * Set <p>指纹信息，由设备指纹采集工具采集获得，格式满足正则表达式：^[0-9a-f]{8}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{16}$</p>
     * @param Identity <p>指纹信息，由设备指纹采集工具采集获得，格式满足正则表达式：^[0-9a-f]{8}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{14}[-][0-9a-f]{16}$</p>
     */
    public void setIdentity(String Identity) {
        this.Identity = Identity;
    }

    /**
     * Get <p>描述信息，如：IP，设备名称等，最大1024字节</p> 
     * @return Description <p>描述信息，如：IP，设备名称等，最大1024字节</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>描述信息，如：IP，设备名称等，最大1024字节</p>
     * @param Description <p>描述信息，如：IP，设备名称等，最大1024字节</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    public DeviceFingerprint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeviceFingerprint(DeviceFingerprint source) {
        if (source.Identity != null) {
            this.Identity = new String(source.Identity);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Identity", this.Identity);
        this.setParamSimple(map, prefix + "Description", this.Description);

    }
}

