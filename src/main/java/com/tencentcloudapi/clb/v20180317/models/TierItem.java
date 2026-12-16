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
package com.tencentcloudapi.clb.v20180317.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TierItem extends AbstractModel {

    /**
    * <p>该分层下的模型显示名称列表。</p><p>至少包含一个模型，模型名称必须是已关联到该模型路由实例的模型。同一分层内不允许重复模型名称。</p>
    */
    @SerializedName("Models")
    @Expose
    private String [] Models;

    /**
    * <p>Tier 标识。</p>
    */
    @SerializedName("TierName")
    @Expose
    private String TierName;

    /**
    * <p>该 tier 的语义描述，作为 Jev 分类的依据。语义路由的非 default tier 必填；default tier 禁止传；</p>
    */
    @SerializedName("TierDescription")
    @Expose
    private String TierDescription;

    /**
     * Get <p>该分层下的模型显示名称列表。</p><p>至少包含一个模型，模型名称必须是已关联到该模型路由实例的模型。同一分层内不允许重复模型名称。</p> 
     * @return Models <p>该分层下的模型显示名称列表。</p><p>至少包含一个模型，模型名称必须是已关联到该模型路由实例的模型。同一分层内不允许重复模型名称。</p>
     */
    public String [] getModels() {
        return this.Models;
    }

    /**
     * Set <p>该分层下的模型显示名称列表。</p><p>至少包含一个模型，模型名称必须是已关联到该模型路由实例的模型。同一分层内不允许重复模型名称。</p>
     * @param Models <p>该分层下的模型显示名称列表。</p><p>至少包含一个模型，模型名称必须是已关联到该模型路由实例的模型。同一分层内不允许重复模型名称。</p>
     */
    public void setModels(String [] Models) {
        this.Models = Models;
    }

    /**
     * Get <p>Tier 标识。</p> 
     * @return TierName <p>Tier 标识。</p>
     */
    public String getTierName() {
        return this.TierName;
    }

    /**
     * Set <p>Tier 标识。</p>
     * @param TierName <p>Tier 标识。</p>
     */
    public void setTierName(String TierName) {
        this.TierName = TierName;
    }

    /**
     * Get <p>该 tier 的语义描述，作为 Jev 分类的依据。语义路由的非 default tier 必填；default tier 禁止传；</p> 
     * @return TierDescription <p>该 tier 的语义描述，作为 Jev 分类的依据。语义路由的非 default tier 必填；default tier 禁止传；</p>
     */
    public String getTierDescription() {
        return this.TierDescription;
    }

    /**
     * Set <p>该 tier 的语义描述，作为 Jev 分类的依据。语义路由的非 default tier 必填；default tier 禁止传；</p>
     * @param TierDescription <p>该 tier 的语义描述，作为 Jev 分类的依据。语义路由的非 default tier 必填；default tier 禁止传；</p>
     */
    public void setTierDescription(String TierDescription) {
        this.TierDescription = TierDescription;
    }

    public TierItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TierItem(TierItem source) {
        if (source.Models != null) {
            this.Models = new String[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new String(source.Models[i]);
            }
        }
        if (source.TierName != null) {
            this.TierName = new String(source.TierName);
        }
        if (source.TierDescription != null) {
            this.TierDescription = new String(source.TierDescription);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "Models.", this.Models);
        this.setParamSimple(map, prefix + "TierName", this.TierName);
        this.setParamSimple(map, prefix + "TierDescription", this.TierDescription);

    }
}

