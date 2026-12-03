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

public class DescribeScoringDetailRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 任务id
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 过滤
    */
    @SerializedName("Filters")
    @Expose
    private EvalFilter [] Filters;

    /**
    * 不包含筛选条件的绝对序号——这是总体的第几条: 从1开始
    */
    @SerializedName("Index")
    @Expose
    private Long Index;

    /**
    * 基于Index和Filters的上一条、下一条
    */
    @SerializedName("Direction")
    @Expose
    private String Direction;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get 任务id 
     * @return TaskId 任务id
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 任务id
     * @param TaskId 任务id
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 过滤 
     * @return Filters 过滤
     */
    public EvalFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set 过滤
     * @param Filters 过滤
     */
    public void setFilters(EvalFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get 不包含筛选条件的绝对序号——这是总体的第几条: 从1开始 
     * @return Index 不包含筛选条件的绝对序号——这是总体的第几条: 从1开始
     */
    public Long getIndex() {
        return this.Index;
    }

    /**
     * Set 不包含筛选条件的绝对序号——这是总体的第几条: 从1开始
     * @param Index 不包含筛选条件的绝对序号——这是总体的第几条: 从1开始
     */
    public void setIndex(Long Index) {
        this.Index = Index;
    }

    /**
     * Get 基于Index和Filters的上一条、下一条 
     * @return Direction 基于Index和Filters的上一条、下一条
     */
    public String getDirection() {
        return this.Direction;
    }

    /**
     * Set 基于Index和Filters的上一条、下一条
     * @param Direction 基于Index和Filters的上一条、下一条
     */
    public void setDirection(String Direction) {
        this.Direction = Direction;
    }

    public DescribeScoringDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeScoringDetailRequest(DescribeScoringDetailRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.Filters != null) {
            this.Filters = new EvalFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new EvalFilter(source.Filters[i]);
            }
        }
        if (source.Index != null) {
            this.Index = new Long(source.Index);
        }
        if (source.Direction != null) {
            this.Direction = new String(source.Direction);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Index", this.Index);
        this.setParamSimple(map, prefix + "Direction", this.Direction);

    }
}

