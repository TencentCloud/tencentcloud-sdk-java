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

public class ListFunctionsRequest extends AbstractModel {

    /**
    * <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime, FunctionName</p>
    */
    @SerializedName("Orderby")
    @Expose
    private String Orderby;

    /**
    * <p>数据偏移量，取值为非负整数，默认值为 0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>返回数据长度，默认值为 20</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>支持FunctionName模糊匹配</p>
    */
    @SerializedName("SearchKey")
    @Expose
    private String SearchKey;

    /**
    * <p>命名空间</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * <p>函数描述，支持模糊搜索</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p><code>过滤特定属性或者有特定标签的函数。</code></p><ul><li>传值方式<br> key-value 进行传值<br>  例如：&quot;Filters&quot;: [{ &quot;Name&quot;: &quot;Status&quot;, &quot;Values&quot;: [&quot;CreateFailed&quot;,&quot;Creating&quot;]}, {&quot;Name&quot;: &quot;Type&quot;,&quot;Values&quot;: [&quot;HTTP&quot;]}]上述条件的函数是，函数状态为创建失败或者创建中，且函数类型为 HTTP 函数</li><li><code>如果通过标签进行过滤：</code>Filter 中  Name 字段需要以 <code>tag-</code> 起始，<code>-</code> 后跟着标签名称，<code>Values</code> 指定对应的标签值<br> 示例值：&quot;Filters&quot;: [{&quot;Name&quot;:&quot;tag-dmtest&quot;,&quot;Values&quot;:[&quot;dmtest&quot;]}]</li><li><code>入参限制：</code><br><code>Filter</code>:对应的<code>Name</code>支持的字段有：<br><code>单 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39;]<br><code>多 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;]</li></ul><p>单次 API 请求的<code>Filters</code> 的上限为<code>10</code>, 即Filters 最多有 10个 {&quot;Name&quot;:&quot;&quot;,&quot;Values&quot;:[]} <code>Name -Values</code> 的键值对。<code>Filter.Values</code>的上限，由 <code>Filter</code> 的 <code>Name</code> 决定。<br>1.[ VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39; ] 过滤的 Name 为这些属性时， Values <code>只能传一个值</code><br> 2.[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;] 过滤的Name 为这些属性时 ，Values <code>至多可以传20个值</code></p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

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
     * Get <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime, FunctionName</p> 
     * @return Orderby <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime, FunctionName</p>
     */
    public String getOrderby() {
        return this.Orderby;
    }

    /**
     * Set <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime, FunctionName</p>
     * @param Orderby <p>根据哪个字段进行返回结果排序,支持以下字段：AddTime, ModTime, FunctionName</p>
     */
    public void setOrderby(String Orderby) {
        this.Orderby = Orderby;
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
     * Get <p>返回数据长度，默认值为 20</p> 
     * @return Limit <p>返回数据长度，默认值为 20</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回数据长度，默认值为 20</p>
     * @param Limit <p>返回数据长度，默认值为 20</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>支持FunctionName模糊匹配</p> 
     * @return SearchKey <p>支持FunctionName模糊匹配</p>
     */
    public String getSearchKey() {
        return this.SearchKey;
    }

    /**
     * Set <p>支持FunctionName模糊匹配</p>
     * @param SearchKey <p>支持FunctionName模糊匹配</p>
     */
    public void setSearchKey(String SearchKey) {
        this.SearchKey = SearchKey;
    }

    /**
     * Get <p>命名空间</p> 
     * @return Namespace <p>命名空间</p>
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>命名空间</p>
     * @param Namespace <p>命名空间</p>
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get <p>函数描述，支持模糊搜索</p> 
     * @return Description <p>函数描述，支持模糊搜索</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>函数描述，支持模糊搜索</p>
     * @param Description <p>函数描述，支持模糊搜索</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p><code>过滤特定属性或者有特定标签的函数。</code></p><ul><li>传值方式<br> key-value 进行传值<br>  例如：&quot;Filters&quot;: [{ &quot;Name&quot;: &quot;Status&quot;, &quot;Values&quot;: [&quot;CreateFailed&quot;,&quot;Creating&quot;]}, {&quot;Name&quot;: &quot;Type&quot;,&quot;Values&quot;: [&quot;HTTP&quot;]}]上述条件的函数是，函数状态为创建失败或者创建中，且函数类型为 HTTP 函数</li><li><code>如果通过标签进行过滤：</code>Filter 中  Name 字段需要以 <code>tag-</code> 起始，<code>-</code> 后跟着标签名称，<code>Values</code> 指定对应的标签值<br> 示例值：&quot;Filters&quot;: [{&quot;Name&quot;:&quot;tag-dmtest&quot;,&quot;Values&quot;:[&quot;dmtest&quot;]}]</li><li><code>入参限制：</code><br><code>Filter</code>:对应的<code>Name</code>支持的字段有：<br><code>单 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39;]<br><code>多 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;]</li></ul><p>单次 API 请求的<code>Filters</code> 的上限为<code>10</code>, 即Filters 最多有 10个 {&quot;Name&quot;:&quot;&quot;,&quot;Values&quot;:[]} <code>Name -Values</code> 的键值对。<code>Filter.Values</code>的上限，由 <code>Filter</code> 的 <code>Name</code> 决定。<br>1.[ VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39; ] 过滤的 Name 为这些属性时， Values <code>只能传一个值</code><br> 2.[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;] 过滤的Name 为这些属性时 ，Values <code>至多可以传20个值</code></p> 
     * @return Filters <p><code>过滤特定属性或者有特定标签的函数。</code></p><ul><li>传值方式<br> key-value 进行传值<br>  例如：&quot;Filters&quot;: [{ &quot;Name&quot;: &quot;Status&quot;, &quot;Values&quot;: [&quot;CreateFailed&quot;,&quot;Creating&quot;]}, {&quot;Name&quot;: &quot;Type&quot;,&quot;Values&quot;: [&quot;HTTP&quot;]}]上述条件的函数是，函数状态为创建失败或者创建中，且函数类型为 HTTP 函数</li><li><code>如果通过标签进行过滤：</code>Filter 中  Name 字段需要以 <code>tag-</code> 起始，<code>-</code> 后跟着标签名称，<code>Values</code> 指定对应的标签值<br> 示例值：&quot;Filters&quot;: [{&quot;Name&quot;:&quot;tag-dmtest&quot;,&quot;Values&quot;:[&quot;dmtest&quot;]}]</li><li><code>入参限制：</code><br><code>Filter</code>:对应的<code>Name</code>支持的字段有：<br><code>单 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39;]<br><code>多 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;]</li></ul><p>单次 API 请求的<code>Filters</code> 的上限为<code>10</code>, 即Filters 最多有 10个 {&quot;Name&quot;:&quot;&quot;,&quot;Values&quot;:[]} <code>Name -Values</code> 的键值对。<code>Filter.Values</code>的上限，由 <code>Filter</code> 的 <code>Name</code> 决定。<br>1.[ VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39; ] 过滤的 Name 为这些属性时， Values <code>只能传一个值</code><br> 2.[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;] 过滤的Name 为这些属性时 ，Values <code>至多可以传20个值</code></p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p><code>过滤特定属性或者有特定标签的函数。</code></p><ul><li>传值方式<br> key-value 进行传值<br>  例如：&quot;Filters&quot;: [{ &quot;Name&quot;: &quot;Status&quot;, &quot;Values&quot;: [&quot;CreateFailed&quot;,&quot;Creating&quot;]}, {&quot;Name&quot;: &quot;Type&quot;,&quot;Values&quot;: [&quot;HTTP&quot;]}]上述条件的函数是，函数状态为创建失败或者创建中，且函数类型为 HTTP 函数</li><li><code>如果通过标签进行过滤：</code>Filter 中  Name 字段需要以 <code>tag-</code> 起始，<code>-</code> 后跟着标签名称，<code>Values</code> 指定对应的标签值<br> 示例值：&quot;Filters&quot;: [{&quot;Name&quot;:&quot;tag-dmtest&quot;,&quot;Values&quot;:[&quot;dmtest&quot;]}]</li><li><code>入参限制：</code><br><code>Filter</code>:对应的<code>Name</code>支持的字段有：<br><code>单 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39;]<br><code>多 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;]</li></ul><p>单次 API 请求的<code>Filters</code> 的上限为<code>10</code>, 即Filters 最多有 10个 {&quot;Name&quot;:&quot;&quot;,&quot;Values&quot;:[]} <code>Name -Values</code> 的键值对。<code>Filter.Values</code>的上限，由 <code>Filter</code> 的 <code>Name</code> 决定。<br>1.[ VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39; ] 过滤的 Name 为这些属性时， Values <code>只能传一个值</code><br> 2.[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;] 过滤的Name 为这些属性时 ，Values <code>至多可以传20个值</code></p>
     * @param Filters <p><code>过滤特定属性或者有特定标签的函数。</code></p><ul><li>传值方式<br> key-value 进行传值<br>  例如：&quot;Filters&quot;: [{ &quot;Name&quot;: &quot;Status&quot;, &quot;Values&quot;: [&quot;CreateFailed&quot;,&quot;Creating&quot;]}, {&quot;Name&quot;: &quot;Type&quot;,&quot;Values&quot;: [&quot;HTTP&quot;]}]上述条件的函数是，函数状态为创建失败或者创建中，且函数类型为 HTTP 函数</li><li><code>如果通过标签进行过滤：</code>Filter 中  Name 字段需要以 <code>tag-</code> 起始，<code>-</code> 后跟着标签名称，<code>Values</code> 指定对应的标签值<br> 示例值：&quot;Filters&quot;: [{&quot;Name&quot;:&quot;tag-dmtest&quot;,&quot;Values&quot;:[&quot;dmtest&quot;]}]</li><li><code>入参限制：</code><br><code>Filter</code>:对应的<code>Name</code>支持的字段有：<br><code>单 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39;]<br><code>多 Value Filter</code>支持的 <code>Name</code> 字段入参：[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;]</li></ul><p>单次 API 请求的<code>Filters</code> 的上限为<code>10</code>, 即Filters 最多有 10个 {&quot;Name&quot;:&quot;&quot;,&quot;Values&quot;:[]} <code>Name -Values</code> 的键值对。<code>Filter.Values</code>的上限，由 <code>Filter</code> 的 <code>Name</code> 决定。<br>1.[ VpcId&#39;, &#39;SubnetId&#39;, &#39;ClsTopicId&#39;, &#39;ClsLogsetId&#39;, &#39;Role&#39;, &#39;CfsId&#39;, &#39;CfsMountInsId&#39;, &#39;Eip&#39; ] 过滤的 Name 为这些属性时， Values <code>只能传一个值</code><br> 2.[&#39;Status&#39;, &#39;Runtime&#39;, &#39;Type&#39;, &#39;PublicNetStatus&#39;, &#39;AsyncRunEnable&#39;, &#39;TraceEnable&#39;, &#39;Stamp&#39;] 过滤的Name 为这些属性时 ，Values <code>至多可以传20个值</code></p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    public ListFunctionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListFunctionsRequest(ListFunctionsRequest source) {
        if (source.Order != null) {
            this.Order = new String(source.Order);
        }
        if (source.Orderby != null) {
            this.Orderby = new String(source.Orderby);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.SearchKey != null) {
            this.SearchKey = new String(source.SearchKey);
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "Orderby", this.Orderby);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "SearchKey", this.SearchKey);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);

    }
}

