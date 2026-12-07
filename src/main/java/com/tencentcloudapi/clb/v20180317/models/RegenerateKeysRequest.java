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

public class RegenerateKeysRequest extends AbstractModel {

    /**
    * <p>模型路由实例ID</p>
    */
    @SerializedName("ModelRouterId")
    @Expose
    private String ModelRouterId;

    /**
    * <p>Key的ID列表</p>
    */
    @SerializedName("KeyIds")
    @Expose
    private String [] KeyIds;

    /**
    * <p>旧Key到期时间</p><p>取值范围：[0, 720]</p><p>单位：小时</p>
    */
    @SerializedName("OldKeyRetentionPeriod")
    @Expose
    private Long OldKeyRetentionPeriod;

    /**
     * Get <p>模型路由实例ID</p> 
     * @return ModelRouterId <p>模型路由实例ID</p>
     */
    public String getModelRouterId() {
        return this.ModelRouterId;
    }

    /**
     * Set <p>模型路由实例ID</p>
     * @param ModelRouterId <p>模型路由实例ID</p>
     */
    public void setModelRouterId(String ModelRouterId) {
        this.ModelRouterId = ModelRouterId;
    }

    /**
     * Get <p>Key的ID列表</p> 
     * @return KeyIds <p>Key的ID列表</p>
     */
    public String [] getKeyIds() {
        return this.KeyIds;
    }

    /**
     * Set <p>Key的ID列表</p>
     * @param KeyIds <p>Key的ID列表</p>
     */
    public void setKeyIds(String [] KeyIds) {
        this.KeyIds = KeyIds;
    }

    /**
     * Get <p>旧Key到期时间</p><p>取值范围：[0, 720]</p><p>单位：小时</p> 
     * @return OldKeyRetentionPeriod <p>旧Key到期时间</p><p>取值范围：[0, 720]</p><p>单位：小时</p>
     */
    public Long getOldKeyRetentionPeriod() {
        return this.OldKeyRetentionPeriod;
    }

    /**
     * Set <p>旧Key到期时间</p><p>取值范围：[0, 720]</p><p>单位：小时</p>
     * @param OldKeyRetentionPeriod <p>旧Key到期时间</p><p>取值范围：[0, 720]</p><p>单位：小时</p>
     */
    public void setOldKeyRetentionPeriod(Long OldKeyRetentionPeriod) {
        this.OldKeyRetentionPeriod = OldKeyRetentionPeriod;
    }

    public RegenerateKeysRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RegenerateKeysRequest(RegenerateKeysRequest source) {
        if (source.ModelRouterId != null) {
            this.ModelRouterId = new String(source.ModelRouterId);
        }
        if (source.KeyIds != null) {
            this.KeyIds = new String[source.KeyIds.length];
            for (int i = 0; i < source.KeyIds.length; i++) {
                this.KeyIds[i] = new String(source.KeyIds[i]);
            }
        }
        if (source.OldKeyRetentionPeriod != null) {
            this.OldKeyRetentionPeriod = new Long(source.OldKeyRetentionPeriod);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelRouterId", this.ModelRouterId);
        this.setParamArraySimple(map, prefix + "KeyIds.", this.KeyIds);
        this.setParamSimple(map, prefix + "OldKeyRetentionPeriod", this.OldKeyRetentionPeriod);

    }
}

