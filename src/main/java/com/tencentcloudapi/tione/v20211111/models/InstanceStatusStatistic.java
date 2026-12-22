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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InstanceStatusStatistic extends AbstractModel {

    /**
    * 节点状态
注意：枚举值
RUNNING (运行中)
DEPLOYING （部署中）
DEPLOY_FAILED （部署失败）
RELEASED （已经释放）
EXCEPTION （异常）
RELEASING （释放中）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceStatus")
    @Expose
    private String InstanceStatus;

    /**
    * 此状态节点总数
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
     * Get 节点状态
注意：枚举值
RUNNING (运行中)
DEPLOYING （部署中）
DEPLOY_FAILED （部署失败）
RELEASED （已经释放）
EXCEPTION （异常）
RELEASING （释放中）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceStatus 节点状态
注意：枚举值
RUNNING (运行中)
DEPLOYING （部署中）
DEPLOY_FAILED （部署失败）
RELEASED （已经释放）
EXCEPTION （异常）
RELEASING （释放中）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInstanceStatus() {
        return this.InstanceStatus;
    }

    /**
     * Set 节点状态
注意：枚举值
RUNNING (运行中)
DEPLOYING （部署中）
DEPLOY_FAILED （部署失败）
RELEASED （已经释放）
EXCEPTION （异常）
RELEASING （释放中）
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceStatus 节点状态
注意：枚举值
RUNNING (运行中)
DEPLOYING （部署中）
DEPLOY_FAILED （部署失败）
RELEASED （已经释放）
EXCEPTION （异常）
RELEASING （释放中）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceStatus(String InstanceStatus) {
        this.InstanceStatus = InstanceStatus;
    }

    /**
     * Get 此状态节点总数
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Count 此状态节点总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set 此状态节点总数
注意：此字段可能返回 null，表示取不到有效值。
     * @param Count 此状态节点总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    public InstanceStatusStatistic() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InstanceStatusStatistic(InstanceStatusStatistic source) {
        if (source.InstanceStatus != null) {
            this.InstanceStatus = new String(source.InstanceStatus);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceStatus", this.InstanceStatus);
        this.setParamSimple(map, prefix + "Count", this.Count);

    }
}

