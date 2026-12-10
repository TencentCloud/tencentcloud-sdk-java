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

public class VersionInfo extends AbstractModel {

    /**
    * <p>内核版本号，可直接作为创建实例的 KernelVersion 参数传入</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * <p>版本标签。取值：stable-稳定版，beta-测试版</p>
    */
    @SerializedName("Tag")
    @Expose
    private String Tag;

    /**
    * <p>版本发布时间，格式 YYYY-MM-DD HH:mm:ss；未记录时为空字符串</p>
    */
    @SerializedName("ReleaseTime")
    @Expose
    private String ReleaseTime;

    /**
     * Get <p>内核版本号，可直接作为创建实例的 KernelVersion 参数传入</p> 
     * @return Version <p>内核版本号，可直接作为创建实例的 KernelVersion 参数传入</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>内核版本号，可直接作为创建实例的 KernelVersion 参数传入</p>
     * @param Version <p>内核版本号，可直接作为创建实例的 KernelVersion 参数传入</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get <p>版本标签。取值：stable-稳定版，beta-测试版</p> 
     * @return Tag <p>版本标签。取值：stable-稳定版，beta-测试版</p>
     */
    public String getTag() {
        return this.Tag;
    }

    /**
     * Set <p>版本标签。取值：stable-稳定版，beta-测试版</p>
     * @param Tag <p>版本标签。取值：stable-稳定版，beta-测试版</p>
     */
    public void setTag(String Tag) {
        this.Tag = Tag;
    }

    /**
     * Get <p>版本发布时间，格式 YYYY-MM-DD HH:mm:ss；未记录时为空字符串</p> 
     * @return ReleaseTime <p>版本发布时间，格式 YYYY-MM-DD HH:mm:ss；未记录时为空字符串</p>
     */
    public String getReleaseTime() {
        return this.ReleaseTime;
    }

    /**
     * Set <p>版本发布时间，格式 YYYY-MM-DD HH:mm:ss；未记录时为空字符串</p>
     * @param ReleaseTime <p>版本发布时间，格式 YYYY-MM-DD HH:mm:ss；未记录时为空字符串</p>
     */
    public void setReleaseTime(String ReleaseTime) {
        this.ReleaseTime = ReleaseTime;
    }

    public VersionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VersionInfo(VersionInfo source) {
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.Tag != null) {
            this.Tag = new String(source.Tag);
        }
        if (source.ReleaseTime != null) {
            this.ReleaseTime = new String(source.ReleaseTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "Tag", this.Tag);
        this.setParamSimple(map, prefix + "ReleaseTime", this.ReleaseTime);

    }
}

