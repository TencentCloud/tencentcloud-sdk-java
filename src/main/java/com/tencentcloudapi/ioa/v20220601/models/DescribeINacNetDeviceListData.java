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
package com.tencentcloudapi.ioa.v20220601.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeINacNetDeviceListData extends AbstractModel {

    /**
    * <p>总数</p>
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
    * <p>网络设备列表</p>
    */
    @SerializedName("NetDeviceList")
    @Expose
    private NetDeviceDetail [] NetDeviceList;

    /**
    * <p>Radius列表</p>
    */
    @SerializedName("RadiusList")
    @Expose
    private NetDevRadiusInfo [] RadiusList;

    /**
     * Get <p>总数</p> 
     * @return Count <p>总数</p>
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set <p>总数</p>
     * @param Count <p>总数</p>
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    /**
     * Get <p>网络设备列表</p> 
     * @return NetDeviceList <p>网络设备列表</p>
     */
    public NetDeviceDetail [] getNetDeviceList() {
        return this.NetDeviceList;
    }

    /**
     * Set <p>网络设备列表</p>
     * @param NetDeviceList <p>网络设备列表</p>
     */
    public void setNetDeviceList(NetDeviceDetail [] NetDeviceList) {
        this.NetDeviceList = NetDeviceList;
    }

    /**
     * Get <p>Radius列表</p> 
     * @return RadiusList <p>Radius列表</p>
     */
    public NetDevRadiusInfo [] getRadiusList() {
        return this.RadiusList;
    }

    /**
     * Set <p>Radius列表</p>
     * @param RadiusList <p>Radius列表</p>
     */
    public void setRadiusList(NetDevRadiusInfo [] RadiusList) {
        this.RadiusList = RadiusList;
    }

    public DescribeINacNetDeviceListData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeINacNetDeviceListData(DescribeINacNetDeviceListData source) {
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
        if (source.NetDeviceList != null) {
            this.NetDeviceList = new NetDeviceDetail[source.NetDeviceList.length];
            for (int i = 0; i < source.NetDeviceList.length; i++) {
                this.NetDeviceList[i] = new NetDeviceDetail(source.NetDeviceList[i]);
            }
        }
        if (source.RadiusList != null) {
            this.RadiusList = new NetDevRadiusInfo[source.RadiusList.length];
            for (int i = 0; i < source.RadiusList.length; i++) {
                this.RadiusList[i] = new NetDevRadiusInfo(source.RadiusList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Count", this.Count);
        this.setParamArrayObj(map, prefix + "NetDeviceList.", this.NetDeviceList);
        this.setParamArrayObj(map, prefix + "RadiusList.", this.RadiusList);

    }
}

