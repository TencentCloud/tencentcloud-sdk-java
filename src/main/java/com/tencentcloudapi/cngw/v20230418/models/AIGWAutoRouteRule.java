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

public class AIGWAutoRouteRule extends AbstractModel {

    /**
    * <p>目标模型服务 ID，必须属于该模型 API 的 ListModelServiceId。</p>
    */
    @SerializedName("ModelServiceId")
    @Expose
    private String ModelServiceId;

    /**
    * <p>内置意图代码，与 IntentId 二选一。</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul>
    */
    @SerializedName("IntentCode")
    @Expose
    private String IntentCode;

    /**
    * <p>自定义意图 ID，与 IntentCode 二选一。</p>
    */
    @SerializedName("IntentId")
    @Expose
    private String IntentId;

    /**
    * <p>意图展示名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IntentName")
    @Expose
    private String IntentName;

    /**
    * <p>目标模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelServiceName")
    @Expose
    private String ModelServiceName;

    /**
    * <p>目标服务当前的指定模型名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>规则来源。不传时保存 Manual。枚举值：Recommend 智能推荐，Manual 手动添加。</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
     * Get <p>目标模型服务 ID，必须属于该模型 API 的 ListModelServiceId。</p> 
     * @return ModelServiceId <p>目标模型服务 ID，必须属于该模型 API 的 ListModelServiceId。</p>
     */
    public String getModelServiceId() {
        return this.ModelServiceId;
    }

    /**
     * Set <p>目标模型服务 ID，必须属于该模型 API 的 ListModelServiceId。</p>
     * @param ModelServiceId <p>目标模型服务 ID，必须属于该模型 API 的 ListModelServiceId。</p>
     */
    public void setModelServiceId(String ModelServiceId) {
        this.ModelServiceId = ModelServiceId;
    }

    /**
     * Get <p>内置意图代码，与 IntentId 二选一。</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul> 
     * @return IntentCode <p>内置意图代码，与 IntentId 二选一。</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul>
     */
    public String getIntentCode() {
        return this.IntentCode;
    }

    /**
     * Set <p>内置意图代码，与 IntentId 二选一。</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul>
     * @param IntentCode <p>内置意图代码，与 IntentId 二选一。</p><p>枚举值：</p><ul><li>Coder： 代码编写</li><li>Math： 数学计算</li><li>Translation： 翻译</li><li>Flash： 快速问答</li><li>Complex： 复杂推理</li></ul>
     */
    public void setIntentCode(String IntentCode) {
        this.IntentCode = IntentCode;
    }

    /**
     * Get <p>自定义意图 ID，与 IntentCode 二选一。</p> 
     * @return IntentId <p>自定义意图 ID，与 IntentCode 二选一。</p>
     */
    public String getIntentId() {
        return this.IntentId;
    }

    /**
     * Set <p>自定义意图 ID，与 IntentCode 二选一。</p>
     * @param IntentId <p>自定义意图 ID，与 IntentCode 二选一。</p>
     */
    public void setIntentId(String IntentId) {
        this.IntentId = IntentId;
    }

    /**
     * Get <p>意图展示名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IntentName <p>意图展示名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIntentName() {
        return this.IntentName;
    }

    /**
     * Set <p>意图展示名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IntentName <p>意图展示名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIntentName(String IntentName) {
        this.IntentName = IntentName;
    }

    /**
     * Get <p>目标模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelServiceName <p>目标模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getModelServiceName() {
        return this.ModelServiceName;
    }

    /**
     * Set <p>目标模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelServiceName <p>目标模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelServiceName(String ModelServiceName) {
        this.ModelServiceName = ModelServiceName;
    }

    /**
     * Get <p>目标服务当前的指定模型名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelName <p>目标服务当前的指定模型名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>目标服务当前的指定模型名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelName <p>目标服务当前的指定模型名。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>规则来源。不传时保存 Manual。枚举值：Recommend 智能推荐，Manual 手动添加。</p> 
     * @return Source <p>规则来源。不传时保存 Manual。枚举值：Recommend 智能推荐，Manual 手动添加。</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>规则来源。不传时保存 Manual。枚举值：Recommend 智能推荐，Manual 手动添加。</p>
     * @param Source <p>规则来源。不传时保存 Manual。枚举值：Recommend 智能推荐，Manual 手动添加。</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    public AIGWAutoRouteRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWAutoRouteRule(AIGWAutoRouteRule source) {
        if (source.ModelServiceId != null) {
            this.ModelServiceId = new String(source.ModelServiceId);
        }
        if (source.IntentCode != null) {
            this.IntentCode = new String(source.IntentCode);
        }
        if (source.IntentId != null) {
            this.IntentId = new String(source.IntentId);
        }
        if (source.IntentName != null) {
            this.IntentName = new String(source.IntentName);
        }
        if (source.ModelServiceName != null) {
            this.ModelServiceName = new String(source.ModelServiceName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelServiceId", this.ModelServiceId);
        this.setParamSimple(map, prefix + "IntentCode", this.IntentCode);
        this.setParamSimple(map, prefix + "IntentId", this.IntentId);
        this.setParamSimple(map, prefix + "IntentName", this.IntentName);
        this.setParamSimple(map, prefix + "ModelServiceName", this.ModelServiceName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "Source", this.Source);

    }
}

