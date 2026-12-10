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

public class AiEngineSpec extends AbstractModel {

    /**
    * <p>是否开通 AI 计算引擎。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>AI 计算引擎使用的安全组ID列表，元素格式为 sg- 加 1-40 位字母或数字，最多 5 个，重复项自动去重；不传时使用平台默认配置。格式非法或超过 5 个返回 InvalidParameterValue.SecurityGroupIds。</p>
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
     * Get <p>是否开通 AI 计算引擎。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p> 
     * @return Enable <p>是否开通 AI 计算引擎。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>是否开通 AI 计算引擎。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p>
     * @param Enable <p>是否开通 AI 计算引擎。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>AI 计算引擎使用的安全组ID列表，元素格式为 sg- 加 1-40 位字母或数字，最多 5 个，重复项自动去重；不传时使用平台默认配置。格式非法或超过 5 个返回 InvalidParameterValue.SecurityGroupIds。</p> 
     * @return SecurityGroupIds <p>AI 计算引擎使用的安全组ID列表，元素格式为 sg- 加 1-40 位字母或数字，最多 5 个，重复项自动去重；不传时使用平台默认配置。格式非法或超过 5 个返回 InvalidParameterValue.SecurityGroupIds。</p>
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>AI 计算引擎使用的安全组ID列表，元素格式为 sg- 加 1-40 位字母或数字，最多 5 个，重复项自动去重；不传时使用平台默认配置。格式非法或超过 5 个返回 InvalidParameterValue.SecurityGroupIds。</p>
     * @param SecurityGroupIds <p>AI 计算引擎使用的安全组ID列表，元素格式为 sg- 加 1-40 位字母或数字，最多 5 个，重复项自动去重；不传时使用平台默认配置。格式非法或超过 5 个返回 InvalidParameterValue.SecurityGroupIds。</p>
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
    }

    public AiEngineSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AiEngineSpec(AiEngineSpec source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);

    }
}

