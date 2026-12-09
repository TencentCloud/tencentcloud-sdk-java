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

public class ModifyAuthConfigRequest extends AbstractModel {

    /**
    * <p>环境id</p>
    */
    @SerializedName("EnvId")
    @Expose
    private String EnvId;

    /**
    * <p>认证配置对象(扁平PascalCase键,PATCH语义)。字段详见 AuthConfig 数据结构。</p>
    */
    @SerializedName("Config")
    @Expose
    private AuthConfig Config;

    /**
     * Get <p>环境id</p> 
     * @return EnvId <p>环境id</p>
     */
    public String getEnvId() {
        return this.EnvId;
    }

    /**
     * Set <p>环境id</p>
     * @param EnvId <p>环境id</p>
     */
    public void setEnvId(String EnvId) {
        this.EnvId = EnvId;
    }

    /**
     * Get <p>认证配置对象(扁平PascalCase键,PATCH语义)。字段详见 AuthConfig 数据结构。</p> 
     * @return Config <p>认证配置对象(扁平PascalCase键,PATCH语义)。字段详见 AuthConfig 数据结构。</p>
     */
    public AuthConfig getConfig() {
        return this.Config;
    }

    /**
     * Set <p>认证配置对象(扁平PascalCase键,PATCH语义)。字段详见 AuthConfig 数据结构。</p>
     * @param Config <p>认证配置对象(扁平PascalCase键,PATCH语义)。字段详见 AuthConfig 数据结构。</p>
     */
    public void setConfig(AuthConfig Config) {
        this.Config = Config;
    }

    public ModifyAuthConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAuthConfigRequest(ModifyAuthConfigRequest source) {
        if (source.EnvId != null) {
            this.EnvId = new String(source.EnvId);
        }
        if (source.Config != null) {
            this.Config = new AuthConfig(source.Config);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnvId", this.EnvId);
        this.setParamObj(map, prefix + "Config.", this.Config);

    }
}

