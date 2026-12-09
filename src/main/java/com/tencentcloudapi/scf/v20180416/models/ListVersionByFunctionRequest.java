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
package com.tencentcloudapi.scf.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ListVersionByFunctionRequest extends AbstractModel {

    /**
    * <p>函数名</p>
    */
    @SerializedName("FunctionName")
    @Expose
    private String FunctionName;

    /**
    * <p>函数所在命名空间</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * <p>数据偏移量，取值为非负整数，默认值为 0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>返回的版本数量，取值为非负整数。省略时按服务端默认条数分页，如需固定条数，请显式填写。传入 0 时返回全部可见版本，包含 $LATEST，并忽略 Offset。传入正数且 Offset 为 0 时，$LATEST 计入返回条数。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime</p>
    */
    @SerializedName("OrderBy")
    @Expose
    private String OrderBy;

    /**
     * Get <p>函数名</p> 
     * @return FunctionName <p>函数名</p>
     */
    public String getFunctionName() {
        return this.FunctionName;
    }

    /**
     * Set <p>函数名</p>
     * @param FunctionName <p>函数名</p>
     */
    public void setFunctionName(String FunctionName) {
        this.FunctionName = FunctionName;
    }

    /**
     * Get <p>函数所在命名空间</p> 
     * @return Namespace <p>函数所在命名空间</p>
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>函数所在命名空间</p>
     * @param Namespace <p>函数所在命名空间</p>
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get <p>数据偏移量，取值为非负整数，默认值为 0。</p> 
     * @return Offset <p>数据偏移量，取值为非负整数，默认值为 0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>数据偏移量，取值为非负整数，默认值为 0。</p>
     * @param Offset <p>数据偏移量，取值为非负整数，默认值为 0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>返回的版本数量，取值为非负整数。省略时按服务端默认条数分页，如需固定条数，请显式填写。传入 0 时返回全部可见版本，包含 $LATEST，并忽略 Offset。传入正数且 Offset 为 0 时，$LATEST 计入返回条数。</p> 
     * @return Limit <p>返回的版本数量，取值为非负整数。省略时按服务端默认条数分页，如需固定条数，请显式填写。传入 0 时返回全部可见版本，包含 $LATEST，并忽略 Offset。传入正数且 Offset 为 0 时，$LATEST 计入返回条数。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回的版本数量，取值为非负整数。省略时按服务端默认条数分页，如需固定条数，请显式填写。传入 0 时返回全部可见版本，包含 $LATEST，并忽略 Offset。传入正数且 Offset 为 0 时，$LATEST 计入返回条数。</p>
     * @param Limit <p>返回的版本数量，取值为非负整数。省略时按服务端默认条数分页，如需固定条数，请显式填写。传入 0 时返回全部可见版本，包含 $LATEST，并忽略 Offset。传入正数且 Offset 为 0 时，$LATEST 计入返回条数。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC</p> 
     * @return Order <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC</p>
     * @param Order <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime</p> 
     * @return OrderBy <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime</p>
     */
    public String getOrderBy() {
        return this.OrderBy;
    }

    /**
     * Set <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime</p>
     * @param OrderBy <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime</p>
     */
    public void setOrderBy(String OrderBy) {
        this.OrderBy = OrderBy;
    }

    public ListVersionByFunctionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListVersionByFunctionRequest(ListVersionByFunctionRequest source) {
        if (source.FunctionName != null) {
            this.FunctionName = new String(source.FunctionName);
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Order != null) {
            this.Order = new String(source.Order);
        }
        if (source.OrderBy != null) {
            this.OrderBy = new String(source.OrderBy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FunctionName", this.FunctionName);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "OrderBy", this.OrderBy);

    }
}

