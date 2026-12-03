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

public class DescribeBaselineComparisonDataRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 已选基线；必须全部存在、全部有读取权限且类别都是 QUALITY 或 EFFICIENCY 【后端校验】任一基线不存在、无权限或类别为 CAPABILITY 时整体失败，不返回部分结果
    */
    @SerializedName("BaselineIds")
    @Expose
    private String [] BaselineIds;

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
     * Get 已选基线；必须全部存在、全部有读取权限且类别都是 QUALITY 或 EFFICIENCY 【后端校验】任一基线不存在、无权限或类别为 CAPABILITY 时整体失败，不返回部分结果 
     * @return BaselineIds 已选基线；必须全部存在、全部有读取权限且类别都是 QUALITY 或 EFFICIENCY 【后端校验】任一基线不存在、无权限或类别为 CAPABILITY 时整体失败，不返回部分结果
     */
    public String [] getBaselineIds() {
        return this.BaselineIds;
    }

    /**
     * Set 已选基线；必须全部存在、全部有读取权限且类别都是 QUALITY 或 EFFICIENCY 【后端校验】任一基线不存在、无权限或类别为 CAPABILITY 时整体失败，不返回部分结果
     * @param BaselineIds 已选基线；必须全部存在、全部有读取权限且类别都是 QUALITY 或 EFFICIENCY 【后端校验】任一基线不存在、无权限或类别为 CAPABILITY 时整体失败，不返回部分结果
     */
    public void setBaselineIds(String [] BaselineIds) {
        this.BaselineIds = BaselineIds;
    }

    public DescribeBaselineComparisonDataRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBaselineComparisonDataRequest(DescribeBaselineComparisonDataRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.BaselineIds != null) {
            this.BaselineIds = new String[source.BaselineIds.length];
            for (int i = 0; i < source.BaselineIds.length; i++) {
                this.BaselineIds[i] = new String(source.BaselineIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamArraySimple(map, prefix + "BaselineIds.", this.BaselineIds);

    }
}

