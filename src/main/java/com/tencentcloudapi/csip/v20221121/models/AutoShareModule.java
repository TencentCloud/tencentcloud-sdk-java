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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AutoShareModule extends AbstractModel {

    /**
    * 计费模块
枚举值：
AKSK：云API异常监测
DNS：DNS威胁监测
SDL：日志分析
DSPM：数据安全态势管理
CSPM：云安全态势管理
CWP：主机安全
IMAGE_SCAN：容器镜像扫描
CONTAINER：容器安全
NET_SCAN：网络漏洞扫描
    */
    @SerializedName("Module")
    @Expose
    private String Module;

    /**
    * 该模块是否已在保存的配置中开启。true 表示已开启自动共享，false 表示未开启。
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
     * Get 计费模块
枚举值：
AKSK：云API异常监测
DNS：DNS威胁监测
SDL：日志分析
DSPM：数据安全态势管理
CSPM：云安全态势管理
CWP：主机安全
IMAGE_SCAN：容器镜像扫描
CONTAINER：容器安全
NET_SCAN：网络漏洞扫描 
     * @return Module 计费模块
枚举值：
AKSK：云API异常监测
DNS：DNS威胁监测
SDL：日志分析
DSPM：数据安全态势管理
CSPM：云安全态势管理
CWP：主机安全
IMAGE_SCAN：容器镜像扫描
CONTAINER：容器安全
NET_SCAN：网络漏洞扫描
     */
    public String getModule() {
        return this.Module;
    }

    /**
     * Set 计费模块
枚举值：
AKSK：云API异常监测
DNS：DNS威胁监测
SDL：日志分析
DSPM：数据安全态势管理
CSPM：云安全态势管理
CWP：主机安全
IMAGE_SCAN：容器镜像扫描
CONTAINER：容器安全
NET_SCAN：网络漏洞扫描
     * @param Module 计费模块
枚举值：
AKSK：云API异常监测
DNS：DNS威胁监测
SDL：日志分析
DSPM：数据安全态势管理
CSPM：云安全态势管理
CWP：主机安全
IMAGE_SCAN：容器镜像扫描
CONTAINER：容器安全
NET_SCAN：网络漏洞扫描
     */
    public void setModule(String Module) {
        this.Module = Module;
    }

    /**
     * Get 该模块是否已在保存的配置中开启。true 表示已开启自动共享，false 表示未开启。 
     * @return Enabled 该模块是否已在保存的配置中开启。true 表示已开启自动共享，false 表示未开启。
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set 该模块是否已在保存的配置中开启。true 表示已开启自动共享，false 表示未开启。
     * @param Enabled 该模块是否已在保存的配置中开启。true 表示已开启自动共享，false 表示未开启。
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    public AutoShareModule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AutoShareModule(AutoShareModule source) {
        if (source.Module != null) {
            this.Module = new String(source.Module);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Module", this.Module);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);

    }
}

