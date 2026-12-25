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

public class CreateBillingPostpaidSWInstancesRequest extends AbstractModel {

    /**
    * 资源组ID
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 纳管的CVM节点列表
    */
    @SerializedName("CVMInstanceIds")
    @Expose
    private String [] CVMInstanceIds;

    /**
    * 第三方节点
    */
    @SerializedName("ExternalNodes")
    @Expose
    private ExternalNode [] ExternalNodes;

    /**
    * 竞价资源购买节点
    */
    @SerializedName("SpotPaidNodes")
    @Expose
    private SpotPaidNode [] SpotPaidNodes;

    /**
     * Get 资源组ID 
     * @return ResourceGroupId 资源组ID
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set 资源组ID
     * @param ResourceGroupId 资源组ID
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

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
     * Get 纳管的CVM节点列表 
     * @return CVMInstanceIds 纳管的CVM节点列表
     */
    public String [] getCVMInstanceIds() {
        return this.CVMInstanceIds;
    }

    /**
     * Set 纳管的CVM节点列表
     * @param CVMInstanceIds 纳管的CVM节点列表
     */
    public void setCVMInstanceIds(String [] CVMInstanceIds) {
        this.CVMInstanceIds = CVMInstanceIds;
    }

    /**
     * Get 第三方节点 
     * @return ExternalNodes 第三方节点
     */
    public ExternalNode [] getExternalNodes() {
        return this.ExternalNodes;
    }

    /**
     * Set 第三方节点
     * @param ExternalNodes 第三方节点
     */
    public void setExternalNodes(ExternalNode [] ExternalNodes) {
        this.ExternalNodes = ExternalNodes;
    }

    /**
     * Get 竞价资源购买节点 
     * @return SpotPaidNodes 竞价资源购买节点
     */
    public SpotPaidNode [] getSpotPaidNodes() {
        return this.SpotPaidNodes;
    }

    /**
     * Set 竞价资源购买节点
     * @param SpotPaidNodes 竞价资源购买节点
     */
    public void setSpotPaidNodes(SpotPaidNode [] SpotPaidNodes) {
        this.SpotPaidNodes = SpotPaidNodes;
    }

    public CreateBillingPostpaidSWInstancesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateBillingPostpaidSWInstancesRequest(CreateBillingPostpaidSWInstancesRequest source) {
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.CVMInstanceIds != null) {
            this.CVMInstanceIds = new String[source.CVMInstanceIds.length];
            for (int i = 0; i < source.CVMInstanceIds.length; i++) {
                this.CVMInstanceIds[i] = new String(source.CVMInstanceIds[i]);
            }
        }
        if (source.ExternalNodes != null) {
            this.ExternalNodes = new ExternalNode[source.ExternalNodes.length];
            for (int i = 0; i < source.ExternalNodes.length; i++) {
                this.ExternalNodes[i] = new ExternalNode(source.ExternalNodes[i]);
            }
        }
        if (source.SpotPaidNodes != null) {
            this.SpotPaidNodes = new SpotPaidNode[source.SpotPaidNodes.length];
            for (int i = 0; i < source.SpotPaidNodes.length; i++) {
                this.SpotPaidNodes[i] = new SpotPaidNode(source.SpotPaidNodes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamArraySimple(map, prefix + "CVMInstanceIds.", this.CVMInstanceIds);
        this.setParamArrayObj(map, prefix + "ExternalNodes.", this.ExternalNodes);
        this.setParamArrayObj(map, prefix + "SpotPaidNodes.", this.SpotPaidNodes);

    }
}

