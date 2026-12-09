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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWIntentRouteRule extends AbstractModel {

    /**
    * <p>意图编码</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul>
    */
    @SerializedName("IntentCode")
    @Expose
    private String IntentCode;

    /**
    * <p>模型服务id</p>
    */
    @SerializedName("ModelServiceId")
    @Expose
    private String ModelServiceId;

    /**
    * <p>意图ID</p>
    */
    @SerializedName("IntentId")
    @Expose
    private String IntentId;

    /**
    * <p>意图名称</p>
    */
    @SerializedName("IntentName")
    @Expose
    private String IntentName;

    /**
    * <p>当前意图路由规则中目标 ModelServiceId 对应的标准模型名称；为空表示未配置。仅对应 TIONE 模型服务时可配置。非空值最长 256 字节，支持中文、英文、数字、下划线和短横线，须以中文、英文或数字开头。同一网关内不同模型 API 不得使用相同的标准模型名称；同一模型 API 内同一模型服务在多处配置时须保持一致。</p>
    */
    @SerializedName("StandardModelName")
    @Expose
    private String StandardModelName;

    /**
    * <p>意图路由的二级路由配置</p>
    */
    @SerializedName("Target")
    @Expose
    private AIGWIntentRouteTarget Target;

    /**
     * Get <p>意图编码</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul> 
     * @return IntentCode <p>意图编码</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul>
     */
    public String getIntentCode() {
        return this.IntentCode;
    }

    /**
     * Set <p>意图编码</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul>
     * @param IntentCode <p>意图编码</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul>
     */
    public void setIntentCode(String IntentCode) {
        this.IntentCode = IntentCode;
    }

    /**
     * Get <p>模型服务id</p> 
     * @return ModelServiceId <p>模型服务id</p>
     */
    public String getModelServiceId() {
        return this.ModelServiceId;
    }

    /**
     * Set <p>模型服务id</p>
     * @param ModelServiceId <p>模型服务id</p>
     */
    public void setModelServiceId(String ModelServiceId) {
        this.ModelServiceId = ModelServiceId;
    }

    /**
     * Get <p>意图ID</p> 
     * @return IntentId <p>意图ID</p>
     */
    public String getIntentId() {
        return this.IntentId;
    }

    /**
     * Set <p>意图ID</p>
     * @param IntentId <p>意图ID</p>
     */
    public void setIntentId(String IntentId) {
        this.IntentId = IntentId;
    }

    /**
     * Get <p>意图名称</p> 
     * @return IntentName <p>意图名称</p>
     */
    public String getIntentName() {
        return this.IntentName;
    }

    /**
     * Set <p>意图名称</p>
     * @param IntentName <p>意图名称</p>
     */
    public void setIntentName(String IntentName) {
        this.IntentName = IntentName;
    }

    /**
     * Get <p>当前意图路由规则中目标 ModelServiceId 对应的标准模型名称；为空表示未配置。仅对应 TIONE 模型服务时可配置。非空值最长 256 字节，支持中文、英文、数字、下划线和短横线，须以中文、英文或数字开头。同一网关内不同模型 API 不得使用相同的标准模型名称；同一模型 API 内同一模型服务在多处配置时须保持一致。</p> 
     * @return StandardModelName <p>当前意图路由规则中目标 ModelServiceId 对应的标准模型名称；为空表示未配置。仅对应 TIONE 模型服务时可配置。非空值最长 256 字节，支持中文、英文、数字、下划线和短横线，须以中文、英文或数字开头。同一网关内不同模型 API 不得使用相同的标准模型名称；同一模型 API 内同一模型服务在多处配置时须保持一致。</p>
     */
    public String getStandardModelName() {
        return this.StandardModelName;
    }

    /**
     * Set <p>当前意图路由规则中目标 ModelServiceId 对应的标准模型名称；为空表示未配置。仅对应 TIONE 模型服务时可配置。非空值最长 256 字节，支持中文、英文、数字、下划线和短横线，须以中文、英文或数字开头。同一网关内不同模型 API 不得使用相同的标准模型名称；同一模型 API 内同一模型服务在多处配置时须保持一致。</p>
     * @param StandardModelName <p>当前意图路由规则中目标 ModelServiceId 对应的标准模型名称；为空表示未配置。仅对应 TIONE 模型服务时可配置。非空值最长 256 字节，支持中文、英文、数字、下划线和短横线，须以中文、英文或数字开头。同一网关内不同模型 API 不得使用相同的标准模型名称；同一模型 API 内同一模型服务在多处配置时须保持一致。</p>
     */
    public void setStandardModelName(String StandardModelName) {
        this.StandardModelName = StandardModelName;
    }

    /**
     * Get <p>意图路由的二级路由配置</p> 
     * @return Target <p>意图路由的二级路由配置</p>
     */
    public AIGWIntentRouteTarget getTarget() {
        return this.Target;
    }

    /**
     * Set <p>意图路由的二级路由配置</p>
     * @param Target <p>意图路由的二级路由配置</p>
     */
    public void setTarget(AIGWIntentRouteTarget Target) {
        this.Target = Target;
    }

    public AIGWIntentRouteRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWIntentRouteRule(AIGWIntentRouteRule source) {
        if (source.IntentCode != null) {
            this.IntentCode = new String(source.IntentCode);
        }
        if (source.ModelServiceId != null) {
            this.ModelServiceId = new String(source.ModelServiceId);
        }
        if (source.IntentId != null) {
            this.IntentId = new String(source.IntentId);
        }
        if (source.IntentName != null) {
            this.IntentName = new String(source.IntentName);
        }
        if (source.StandardModelName != null) {
            this.StandardModelName = new String(source.StandardModelName);
        }
        if (source.Target != null) {
            this.Target = new AIGWIntentRouteTarget(source.Target);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "IntentCode", this.IntentCode);
        this.setParamSimple(map, prefix + "ModelServiceId", this.ModelServiceId);
        this.setParamSimple(map, prefix + "IntentId", this.IntentId);
        this.setParamSimple(map, prefix + "IntentName", this.IntentName);
        this.setParamSimple(map, prefix + "StandardModelName", this.StandardModelName);
        this.setParamObj(map, prefix + "Target.", this.Target);

    }
}

