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
package com.tencentcloudapi.es.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GrayUpgradeOperation extends AbstractModel {

    /**
    * <p>灰度升级流程状态</p><p>枚举值：</p><ul><li>rolling： 滚动中</li><li>waiting_decision： 待决策</li><li>rolling_back： 回滚中</li><li>succeeded： 已成功</li><li>rolled_back： 已回滚</li><li>failed： 失败</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>灰度流程当前节点可执行动作</p><p>枚举值：</p><ul><li>continue： 继续</li><li>replace： 下线并补扩恢复</li><li>pause： 暂停</li></ul>
    */
    @SerializedName("AvailableActions")
    @Expose
    private String [] AvailableActions;

    /**
    * <p>灰度批次详情</p>
    */
    @SerializedName("Batches")
    @Expose
    private GrayBatch [] Batches;

    /**
     * Get <p>灰度升级流程状态</p><p>枚举值：</p><ul><li>rolling： 滚动中</li><li>waiting_decision： 待决策</li><li>rolling_back： 回滚中</li><li>succeeded： 已成功</li><li>rolled_back： 已回滚</li><li>failed： 失败</li></ul> 
     * @return Status <p>灰度升级流程状态</p><p>枚举值：</p><ul><li>rolling： 滚动中</li><li>waiting_decision： 待决策</li><li>rolling_back： 回滚中</li><li>succeeded： 已成功</li><li>rolled_back： 已回滚</li><li>failed： 失败</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>灰度升级流程状态</p><p>枚举值：</p><ul><li>rolling： 滚动中</li><li>waiting_decision： 待决策</li><li>rolling_back： 回滚中</li><li>succeeded： 已成功</li><li>rolled_back： 已回滚</li><li>failed： 失败</li></ul>
     * @param Status <p>灰度升级流程状态</p><p>枚举值：</p><ul><li>rolling： 滚动中</li><li>waiting_decision： 待决策</li><li>rolling_back： 回滚中</li><li>succeeded： 已成功</li><li>rolled_back： 已回滚</li><li>failed： 失败</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>灰度流程当前节点可执行动作</p><p>枚举值：</p><ul><li>continue： 继续</li><li>replace： 下线并补扩恢复</li><li>pause： 暂停</li></ul> 
     * @return AvailableActions <p>灰度流程当前节点可执行动作</p><p>枚举值：</p><ul><li>continue： 继续</li><li>replace： 下线并补扩恢复</li><li>pause： 暂停</li></ul>
     */
    public String [] getAvailableActions() {
        return this.AvailableActions;
    }

    /**
     * Set <p>灰度流程当前节点可执行动作</p><p>枚举值：</p><ul><li>continue： 继续</li><li>replace： 下线并补扩恢复</li><li>pause： 暂停</li></ul>
     * @param AvailableActions <p>灰度流程当前节点可执行动作</p><p>枚举值：</p><ul><li>continue： 继续</li><li>replace： 下线并补扩恢复</li><li>pause： 暂停</li></ul>
     */
    public void setAvailableActions(String [] AvailableActions) {
        this.AvailableActions = AvailableActions;
    }

    /**
     * Get <p>灰度批次详情</p> 
     * @return Batches <p>灰度批次详情</p>
     */
    public GrayBatch [] getBatches() {
        return this.Batches;
    }

    /**
     * Set <p>灰度批次详情</p>
     * @param Batches <p>灰度批次详情</p>
     */
    public void setBatches(GrayBatch [] Batches) {
        this.Batches = Batches;
    }

    public GrayUpgradeOperation() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GrayUpgradeOperation(GrayUpgradeOperation source) {
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.AvailableActions != null) {
            this.AvailableActions = new String[source.AvailableActions.length];
            for (int i = 0; i < source.AvailableActions.length; i++) {
                this.AvailableActions[i] = new String(source.AvailableActions[i]);
            }
        }
        if (source.Batches != null) {
            this.Batches = new GrayBatch[source.Batches.length];
            for (int i = 0; i < source.Batches.length; i++) {
                this.Batches[i] = new GrayBatch(source.Batches[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArraySimple(map, prefix + "AvailableActions.", this.AvailableActions);
        this.setParamArrayObj(map, prefix + "Batches.", this.Batches);

    }
}

